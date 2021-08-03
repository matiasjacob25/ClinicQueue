package com.example.clinicapp;

import android.util.Base64;
import android.util.Log;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

public class DataSaver {
    private static String toByteString(Serializable tcpPacket){  //convert Object to String
        try {
            ByteArrayOutputStream bs = new ByteArrayOutputStream();
            ObjectOutputStream objStream = new ObjectOutputStream(bs);
            objStream.writeObject(tcpPacket);
            return Base64.encodeToString(bs.toByteArray(), Base64.DEFAULT);
        }
        catch(Exception e){
            Log.i("unexpected error","toByteArray");
            return null;
        }
    }
    private static Serializable toObj(String bytes){  //convert String to Object
        try {
            byte[] b=Base64.decode(bytes,Base64.DEFAULT);
            ByteArrayInputStream bs = new ByteArrayInputStream(b);
            ObjectInputStream objStream = new ObjectInputStream(bs);
            return (Serializable)objStream.readObject();
        }
        catch(Exception e){
            Log.i("unexpected error","byteToObj");
            return null;
        }
    }
    static public void save(Storable a){
        if(a.get_path()==null)return;
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference();
        ref.child(a.get_path()).setValue(toByteString(a.get_my_copy()));
    }
    static public void load(Storable a){
        if(a.get_path()==null)return;
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference().child(a.get_path());
        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                Object tmp = toObj(dataSnapshot.getValue(String.class));
                if(tmp==null)return;
                a.load_data(tmp);
            }
            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Log.i("onCancelled", "Failed to read value.");
            }
        });
    }
}
