package com.example.clinicapp;
import java.lang.Math;
public class User {
    int id;
    String username;
    String password;
    public User(String username, String password){
        id=Math.max(PatientDatabase.maxId(),DoctorDatabase.maxId())+1;  //to be modified later
        this.username=username;
        this.password=password;
    }
}
