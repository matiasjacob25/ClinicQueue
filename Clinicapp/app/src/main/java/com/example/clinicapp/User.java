package com.example.clinicapp;
import java.io.Serializable;
import java.lang.Math;
public class User implements Serializable, Comparable<User>{
    private static int max_set_id=-1;
    int id;
    String username;
    String password;
    String name;
    public User(String username, String password, String name){
        id=Math.max(Math.max(PatientDatabase.maxId(),DoctorDatabase.maxId()), max_set_id)+1;  //to be modified later
        max_set_id=id;
        this.username=username;
        this.password=password;
        this.name=name;
    }
    @Override
    public String toString(){
        return "<< id: "+id+" username: "+username+" password: "+password+" max_set_id: "+max_set_id+" >>";
    }
    @Override
    public int compareTo(User a){
        int ret=name.compareTo(a.name);
        if(ret==0) return ((Integer)id).compareTo(a.id);
        return ret;
    }
    @Override
    public boolean equals(Object a){
        if(a==null)return false;
        if(a.getClass()!=getClass())return false;
        return id==((User)a).id;
    }
}
