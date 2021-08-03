package com.example.clinicapp;

public abstract class Id{
    private int id;
    Id(){
        id=AccountManager.assignNewId();
    }
    public int getId(){
        return id;
    }
    @Override
    public boolean equals(Object a){
        if(a==null)return false;
        if(a.getClass()!=getClass())return false;
        return id == ((Id)a).id;
    }
}
