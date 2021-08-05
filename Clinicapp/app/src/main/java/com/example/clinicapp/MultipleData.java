package com.example.clinicapp;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class MultipleData implements Storable{
    private HashMap<String, Integer> types=new HashMap<>();
    String path;

    public MultipleData(String[] items) {
        for(String it:items){
            types.put(it.toLowerCase(),types.size());
        }
        path=null;
    }
    public String getString(int id){
        for (Map.Entry<String, Integer> entry : types.entrySet()) {
            String key = entry.getKey();
            Integer value = entry.getValue();
            if(value.equals(id)) {
                return key;
            }
        }
        return null;
    }
    public int get_type_id(String f){
        f=f.toLowerCase();
        if(types.containsKey(f)){
            return types.get(f);
        }
        int ret=types.size();
        types.put(f,ret);
        DataSaver.save(this);
        return ret;
    }
    public MultipleData(String path) {
        this.path=path;
    }
    @Override
    public void load_data(Object a){
        types=(HashMap<String, Integer>)a;
    }
    @Override
    public Serializable get_my_copy(){
        return types;
    }
    @Override
    public String get_path(){
        return path;
    }
    public List<String> getList(){ //return a list of existing specialization
        List<String> a=new ArrayList<>();
        a.addAll(types.keySet());
        return a;
    }
}
