package com.example.clinicapp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.ArrayList;
import java.lang.Math;
import java.util.Collections;
import java.util.List;

import android.util.Log;

public abstract class Database implements Storable, LoginChecker, SignupProcessor, UserDatabase {
    protected HashMap<Integer, Id> data=new HashMap<>();
    protected HashMap<Integer, Id> data_removed=new HashMap<>();
    Database(){
    }
    @Override
    public void addItem(Id user){
        data.put(user.getId(), user);
        DataSaver.save(this);
    }
    //return null if does not exist
    @Override
    public Id findById(int id){
        Id tmp;
        if((tmp=data.get(id))!=null)return tmp;
        if((tmp=data_removed.get(id))!=null)return tmp;
        return null;
    }
    @Override
    public void removeItem(int id){
        Id tmp;
        if((tmp=data.get(id))!=null){
            data_removed.put(tmp.getId(),tmp);
            data.remove(id);
        }
        DataSaver.save(this);
    }
    //return null if does not exist
    //!! does not check data_removed
    @Override
    public User findByUsername(String s){
        for(Id a: data.values()){
            if(((User)a).getUsername().equals(s)){
                return (User)a;
            }
        }
        return null;
    }
    //only look at un-removed data
    //it will return ids in alphabetical order of name
    //findByFilter(null): return list of all ids
    @Override
    public List<Integer> findByFilter(Filter[] filters){
        ArrayList<User> results=new ArrayList<>();
        for(Id a: data.values()) {
            boolean pass = true;
            if (filters != null) {
                for (Filter f : filters) {
                    if(f!=null) pass &= f.match((User)a);
                }
            }
            if (pass) {
                results.add((User)a);
            }
        }
        Collections.sort(results);
        ArrayList<Integer> ret=new ArrayList<>();
        for(User f:results){
            ret.add(f.getId());
        }
        return ret;
    }
    @Override
    public int maxKey(){
        int mx=-1;
        if(!data.isEmpty())mx=Collections.max(data.keySet());
        if(!data_removed.isEmpty())mx=Math.max(mx,Collections.max(data_removed.keySet()));
        return mx;
    }

    @Override
    public Serializable get_my_copy(){
        ArrayList<Object> tmp = new ArrayList<>();
        tmp.add(data);
        tmp.add(data_removed);
        return tmp;
    }
    @Override
    public void load_data(Object a){
        ArrayList<Object> tmp = (ArrayList<Object>)a;
        if(tmp==null){
            Log.i("info","No database");
            return;
        }
        data=(HashMap<Integer, Id>)tmp.get(0);
        data_removed=(HashMap<Integer, Id>)tmp.get(1);
    }
    @Override
    public String toString(){  //for debugging purpose
        String ret="data: \n\n";
        for(Id f:data.values()){
            ret+=(User)f+"\n";
        }
        return ret;
        /*ret+="\n data_removed: \n\n";
        for(Id f:data_removed.values()){
            ret+=(User)f+"\n";
        }
        return ret;*/
    }
    //return -1 if login check failed
    //return user id if login succeeded
    @Override
    public int loginCheck(String username, String password){
        User a = findByUsername(username);
        if(a!=null && a.getPassword().equals(password))return a.getId();
        return -1;
    }
    @Override
    public boolean signup(User a){
        if(a==null)return false;
        if(findByUsername(a.getUsername())!=null)return false;
        addItem(a);
        return true;
    }

}
