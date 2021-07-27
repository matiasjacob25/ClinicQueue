package com.example.clinicapp;
import java.util.HashMap;
import java.util.ArrayList;
import java.lang.Math;
public abstract class Database {
    protected HashMap<Integer, User> data=new HashMap<>();
    protected HashMap<Integer, User> data_removed=new HashMap<>();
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
    //only look at un-removed data
    protected ArrayList<User> findByFilter(Filter[] filters){
        ArrayList<User> results=new ArrayList<User>();
        for(User a: data.values()){
            boolean pass=true;
            for(Filter f: filters){
                pass&=filters.match(a);
            }
            if(pass){
                results.add(a);
            }
        }
        return results;
    }
    protected int getMaxId(){
        int ret=-1;
        for(int a: data.keySet()){
            ret=Math.max(ret,a);
        }
        for(int a:data_removed.keySet()){
            ret=Math.max(ret,a);
        }
        return ret;
    }
}
