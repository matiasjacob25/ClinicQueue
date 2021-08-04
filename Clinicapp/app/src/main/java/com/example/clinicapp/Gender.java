package com.example.clinicapp;

import java.io.Serializable;

public class Gender implements Serializable {
    private static final long serialVersionUID = 1038872419223307590L;
    static private MultipleData types = new MultipleData(new String[]{"Male", "Female", "Other"});
    int type_id;
    Gender(int type_id_){
        type_id=type_id_;
    }
    Gender(String type){  //type can be lower or upper whatever you want
        type_id=types.get_type_id(type);
    }
    static MultipleData getInstance(){
        return types;
    }
    static public String getString(int id){
        return types.getString(id);
    }
}
