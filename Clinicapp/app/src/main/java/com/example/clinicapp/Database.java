package com.example.clinicapp;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import android.util.Base64;
import java.util.HashMap;
import java.util.ArrayList;
import java.lang.Math;
import java.util.Collections;
import android.content.Context;
import android.util.Log;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

//Don't forget to call load_data first
public abstract class Database implements Storable{
    protected HashMap<Integer, User> data=null;
    protected HashMap<Integer, User> data_removed=null;
    protected void addItem(User user){
        data.put(user.id, user);
    }
    //return null if does not exist
    protected User findById(int id){
        User tmp;
        if((tmp=data.get(id))!=null)return tmp;
        if((tmp=data_removed.get(id))!=null)return tmp;
        return null;
    }
    protected void removeItem(int id){
        User tmp;
        if((tmp=data.get(id))!=null){
            data_removed.put(tmp.id,tmp);
            data.remove(id);
        }
    }
    //return null if does not exist
    //!! does not check data_removed
    User findByUsername(String s){
        for(User a: data.values()){
            if(a.username.equals(s)){
                return a;
            }
        }
        return null;
    }
    //only look at un-removed data
    protected ArrayList<User> findByFilter(Filter[] filters){
        ArrayList<User> results=new ArrayList<User>();
        for(User a: data.values()){
            boolean pass=true;
            for(Filter f: filters){
                pass&=f.match(a);
            }
            if(pass){
                results.add(a);
            }
        }
        return results;
    }
    protected int maxKey(){
        int mx=-1;
        if(!data.isEmpty())mx=Collections.max(data.keySet());
        if(!data_removed.isEmpty())mx=Math.max(mx,Collections.max(data_removed.keySet()));
        return mx;
    }
    private static String toByteString(Object tcpPacket){
        ByteArrayOutputStream bs = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objStream = new ObjectOutputStream(bs);
            objStream.writeObject(tcpPacket);
        }
        catch(Exception e){
            Log.i("unexpected error","toByteArray");
        }
        return Base64.encodeToString(bs.toByteArray(), Base64.DEFAULT);
    }
    private static Object byteToObj(String bytes){
        try {
            byte[] b=Base64.decode(bytes,Base64.DEFAULT);
            ByteArrayInputStream bs = new ByteArrayInputStream(b);
            ObjectInputStream objStream = new ObjectInputStream(bs);
            return objStream.readObject();
        }
        catch(Exception e){
            Log.i("unexpected error","byteToObj");
        }
        return null;
    }
    @Override
    public void save_data(Context c){
        /*try {
            ArrayList<Object> tmp = new ArrayList<>();
            tmp.add(data);
            tmp.add(data_removed);
            FileOutputStream fos = c.openFileOutput(get_path(), Context.MODE_PRIVATE);
            ObjectOutputStream oos=new ObjectOutputStream(fos);
            oos.writeObject(tmp);
            oos.close();
        }
        catch(Exception e){
          e.printStackTrace();
        }*/
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference();
        ArrayList<Object> tmp = new ArrayList<>();
        tmp.add(data);
        tmp.add(data_removed);
        ref.child(get_path()).child("tmp1").setValue(toByteString(tmp));
    }
    @Override
    public void load_data(Context c){
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference().child(get_path()).child("tmp1");
        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated
                ArrayList<Object> tmp = (ArrayList<Object>)byteToObj(dataSnapshot.getValue(String.class));
                if(tmp==null){
                    //initialize
                    data = new HashMap<>();
                    data_removed=new HashMap<>();
                    return;
                }
                data=(HashMap<Integer, User>)tmp.get(0);
                data_removed=(HashMap<Integer, User>)tmp.get(1);
            }

            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                //Log.w(TAG, "Failed to read value.", error.toException());
            }
        });

        /*FileInputStream fis;
        try {
            fis = c.openFileInput(get_path());
        }
        catch(Exception e) {
            //initialize
            data = new HashMap<>();
            data_removed=new HashMap<>();
            return;
        }
        try{
            ObjectInputStream oos=new ObjectInputStream(fis);
            ArrayList<Object> tmp = (ArrayList<Object>)oos.readObject();
            oos.close();
            data=(HashMap<Integer, User>)tmp.get(0);
            data_removed=(HashMap<Integer, User>)tmp.get(1);
        }
        catch(Exception e){
            e.printStackTrace();
        }*/
    }
    @Override
    public String toString(){
        String ret="data: \n";
        for(User f:data.values()){
            ret+=f;
        }
        ret+=" data_removed: \n";
        for(User f:data_removed.values()){
            ret+=f;
        }
        return ret;
    }
}
