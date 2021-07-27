package com.example.clinicapp;
import java.lang.Math;
public class User {
    static int offset=1;  //to avoid conflict
    int id;
    String username;
    String password;
    public User(String username, String password){
        id=Math.max(PatientDatabase.maxId(),DoctorDatabase.maxId())+(offset++);  //to be modified later
        this.username=username;
        this.password=password;
    }
}
