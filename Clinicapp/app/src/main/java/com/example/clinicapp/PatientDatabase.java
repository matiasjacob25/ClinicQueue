
package com.example.clinicapp;

public class PatientDatabase extends Database{
    private boolean data_loaded=false;
    private PatientDatabase(){
        super();
    }
    private static PatientDatabase instance=new PatientDatabase();
    public static PatientDatabase getInstance(){
        return instance;
    }
    public static void removePatient(int id){
        instance.removeItem(id);
    }
    public static Patient findPatientById(int id){
        return (Patient)instance.findById(id);
    }
    public static int maxId(){
        return instance.maxKey();
    }
    public static Patient findPatientByUsername(String username){return (Patient)instance.findByUsername(username);}
    @Override
    public String get_path(){
        return "PatientDatabase";
    }
}