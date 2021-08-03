package com.example.clinicapp;

public interface BasicDatabase {
    public void addItem(Id user);
    //return null if does not exist
    public Id findById(int id);
    public void removeItem(int id);
    public int maxKey();  //return max id
}
