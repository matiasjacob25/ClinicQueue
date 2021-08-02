package com.example.clinicapp;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import android.util.Base64;

import java.io.Serializable;
import java.util.HashMap;
import java.util.ArrayList;
import java.lang.Math;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.ArrayList;

import android.util.Log;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public abstract class Database implements Storable, LoginChecker, SignupProcessor{ private boolean data_loaded=false;
    protected HashMap<Integer, User> data=new HashMap<Integer, User>();
    protected HashMap<Integer, User> data_removed=new HashMap<Integer, User>();
    Database(){
        load_data();
    }
    protected void addItem(User user){
        data.put(user.id, user);save_data();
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
        save_data();//!!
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
    //it will return ids in alphabetical order of name
    //findByFilter(null): return list of all ids
    protected List<Integer> findByFilter(Filter[] filters){
        ArrayList<Integer> results=new ArrayList<Integer>();
        for(User a: data.values()) {
            boolean pass = true;
            if (filters != null) {
                for (Filter f : filters) {
                    pass &= f.match(a);
                }
            }
            if (pass) {
                results.add(a.id);
            }
        }
        Collections.sort(results);
        return results;
    }
    protected int maxKey(){
        int mx=-1;
        if(!data.isEmpty())mx=Collections.max(data.keySet());
        if(!data_removed.isEmpty())mx=Math.max(mx,Collections.max(data_removed.keySet()));
        return mx;
    }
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
    @Override
    public void save_data(){
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference();
        ArrayList<Object> tmp = new ArrayList<>();
        tmp.add(data);
        tmp.add(data_removed);
        ref.child(get_path()).child("tmp1").setValue(toByteString(tmp));
    }
    @Override
    public void load_data(){
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference().child(get_path()).child("tmp1");
        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                ArrayList<Object> tmp = (ArrayList<Object>)toObj(dataSnapshot.getValue(String.class));
                if(tmp==null){
                    Log.i("info","No database");
                    return;
                }
                data=(HashMap<Integer, User>)tmp.get(0);
                data_removed=(HashMap<Integer, User>)tmp.get(1);
            }
            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Log.i("onCancelled", "Failed to read value.");
            }
        });
    }
    @Override
    public String toString(){  //for debugging purpose
        String ret="data: \n\n";
        for(User f:data.values()){
            ret+=f+"\n";
        }
        ret+="\n data_removed: \n\n";
        for(User f:data_removed.values()){
            ret+=f+"\n";
        }
        return ret;
    }
    @Override
    public User login(String username, String password){
        User a = findByUsername(username);
        if(a!=null && a.password.equals(password))return a;
        return null;
    }
    @Override
    public boolean signup(User a){
        if(a==null)return false;
        if(findByUsername(a.username)!=null)return false;
        addItem(a);
        return true;
    }

}
