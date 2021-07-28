package com.example.clinicapp;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.ArrayList;
import java.lang.Math;
import java.util.Collections;
import android.content.Context;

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

    @Override
    public void save_data(Context c){
        try {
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
        }
    }
    @Override
    public void load_data(Context c){
        FileInputStream fis;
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
        }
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
