package com.example.clinicapp;
import java.io.Serializable;
import java.lang.Math;
public class User extends Id implements Serializable, Comparable<User>{
    private static final long serialVersionUID = -8035191354951650834L;
    private String username;
    private String password;
    private String name;
    public User(String username, String password, String name){
        super();
        this.username=username;
        this.password=password;
        this.name=name;
    }
    @Override
    public String toString(){
        return "<< id: "+getId()+" username: "+username+" password: "+password +"name: "+name+" >>";
    }
    @Override
    public int compareTo(User a){
        int ret=name.compareTo(a.name);
        if(ret==0) return ((Integer)getId()).compareTo(a.getId());
        return ret;
    }
    public String getName(){
        return name;
    }
    public String getUsername(){
        return username;
    }
    public String getPassword(){
        return password;
    }
}
