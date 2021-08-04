package com.example.clinicapp;

import java.io.Serializable;

public abstract class Id implements Serializable {
    private static final long serialVersionUID = 8487518122043872553L;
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
