package com.example.clinicapp;

public class AccountManager{
    static private int current_user=-1;
    static private boolean login_type=false; // false: patient, true: doctor
    private AccountManager(){

    }
    public static User obtainCurrentUser(){
        if(current_user==-1)return null;
        if(login_type==false)return PatientDatabase.findPatientById(current_user);
        return DoctorDatabase.findDoctorById(current_user);
    }
    public static void logout(){
        current_user=-1;
    }
    //return true iff login succeeded
    public static boolean loginAsPatient(String username, String password){
        login_type=false;
        current_user=PatientDatabase.getInstance().loginCheck(username,password);
        return current_user!=-1;
    }
    public static boolean loginAsDoctor(String username, String password){
        login_type=true;
        current_user=DoctorDatabase.getInstance().loginCheck(username,password);
        return current_user!=-1;
    }
}
