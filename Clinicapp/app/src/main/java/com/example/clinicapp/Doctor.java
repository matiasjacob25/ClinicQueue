package com.example.clinicapp;

public class Doctor extends User{
    private String name;
    private String gender;


    Doctor(String username, String password){  //please modify it
        super(username,password);  //call super
    }
}
