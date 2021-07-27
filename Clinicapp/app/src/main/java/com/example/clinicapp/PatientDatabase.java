package com.example.clinicapp;

public class PatientDatabase extends Database{
    private PatientDatabase(){

    }
    private static PatientDatabase instance=new PatientDatabase();
    public static PatientDatabase getInstance(){
        return instance;
    }
    public static void registerPatient(Patient a){
        instance.addItem((User)a);
    }
    public static void removePatient(int id){
        instance.removeItem(id);
    }
    public static Patient findPatientById(int id){
        return (Patient)instance.findById(id);
    }
    public static int maxId(){
        return instance.getMaxId();
    }
    public static void save_data(){

    }
    public static void load_data(){

    }
}
