package com.example.clinicapp;
import java.io.Serializable;
import java.lang.Math;
public class User implements Serializable {
    int id;
    String username;
    String password;

    private static int max_set_id = -1;

    public User(String username, String password){
        id=Math.max(Math.max(PatientDatabase.maxId(),DoctorDatabase.maxId()), max_set_id)+1;  //to be modified later
        max_set_id=id;
        this.username=username;
        this.password=password;
    }
    @Override
    public String toString(){
        return "<< id: "+id+"username: "+username+"password: "+password+"max_set_id: "+max_set_id+" >>";
    }
}
