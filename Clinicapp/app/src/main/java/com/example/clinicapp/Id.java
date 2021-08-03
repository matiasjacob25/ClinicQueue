package com.example.clinicapp;

import java.io.Serializable;

public abstract class Id implements Serializable {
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
