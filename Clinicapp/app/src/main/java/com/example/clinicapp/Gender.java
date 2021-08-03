package com.example.clinicapp;


import java.util.Set;

public class Gender {
    static final String[] genders = {"Male", "Female", "Other"};
    static private MultipleData types = new MultipleData("Gender");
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
}
