package com.example.clinicapp;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

public class Specialization implements Serializable{
    private static final long serialVersionUID = 2862738559467231607L;
    static private MultipleData types = new MultipleData("Specialization");;
    int type_id;
    Specialization(int type_id_){
        type_id=type_id_;
    }
    Specialization(String type){  //type can be lower or upper whatever you want
        type_id=types.get_type_id(type);
    }
    static public List<String> getList(){ //return a list of existing specialization
        return types.getList();
    }
    static void add_specialization(String f){
        types.get_type_id(f);
    }
    static MultipleData getInstance(){
        return types;
    }
    static public String getString(int id) {
        return types.getString(id);
    }
}
