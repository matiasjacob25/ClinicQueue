package com.example.clinicapp;

public class DoctorDatabase extends Database{
    private DoctorDatabase(){

    }
    private static DoctorDatabase instance=new DoctorDatabase();
    public static DoctorDatabase getInstance(){
        return instance;
    }
    public static void registerDoctor(Doctor a){
        instance.addItem((User)a);
    }
    public static void removeDoctor(int id){
        instance.removeItem(id);
    }
    public static Doctor findDoctorById(int id){
        return (Doctor)instance.findById(id);
    }
    public static int maxId(){
        return instance.getMaxId();
    }
    public static void save_data(){
        //tba
    }
    public static void load_data(){

    }
}
