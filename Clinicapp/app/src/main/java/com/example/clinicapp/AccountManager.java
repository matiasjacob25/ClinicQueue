package com.example.clinicapp;

import java.io.Serializable;

public class AccountManager implements Storable{
    static private int current_user=-1;
    static private boolean login_type=false; // false: patient, true: doctor
    static private int cur_available_id=100;
    static private AccountManager instance=new AccountManager();
    @Override
    public void load_data(Object a){
        cur_available_id=(int)(a);
    }
    @Override
    public String get_path(){
        return "cur_available_id";
    }
    @Override
    public Serializable get_my_copy(){
        return (Integer)cur_available_id;
    }
    public static int assignNewId(){
        cur_available_id++;
        DataSaver.save(instance);
        return cur_available_id-1;
    }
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
    //return -1 if failed
    //return ids if succeeded
    public int make_appointment(){
        return -1;
    }
}
