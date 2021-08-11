package com.example.clinicapp;

import java.io.Serializable;
import java.util.Date;

public class AccountManager implements Storable,LoginModel{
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
    public static AccountManager getInstance(){
        return instance;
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
    public boolean loginAsPatient(String username, String password){
        login_type=false;
        current_user=PatientDatabase.getInstance().loginCheck(username,password);
        return current_user!=-1;
    }
    public boolean loginAsDoctor(String username, String password){
        login_type=true;
        current_user=DoctorDatabase.getInstance().loginCheck(username,password);
        return current_user!=-1;
    }
    @Override
    public boolean isPatientFound(String username, String password){
        return loginAsPatient(username,password);
    }
    @Override
    public boolean isDoctorFound(String username, String password){
        return loginAsDoctor(username,password);
    }
    //return patient's id who book
    //return -1 if bookable
    //return -2 if time has passed or other reasons
    public static int checkStatus(int patient_id, int doctor_id,Date d){
        int status1=PatientDatabase.findPatientById(patient_id).checkStatus(d);
        int status2=DoctorDatabase.findDoctorById(doctor_id).checkStatus(d);
        if(status1==-1&&status2==-1)return -1;
        if(status2==patient_id)return patient_id;
        if(status1!=-1) return -2;
        return status2;
    }
    public static int checkStatus(int patient_id, int doctor_id,int year,int month,int day, int hour){
        Date d = new Date (year-1900,month-1,day,hour,0);
        return checkStatus(patient_id,doctor_id,d);
    }
    public static void cancel_appointment(int appointment_id){
        AppointmentService appointment = new AppointmentService(appointment_id);
        appointment.getPatient().cancelSchedule((PatientAppointmentService)appointment);
        appointment.getDoctor().cancelSchedule((DoctorAppointmentService)appointment);
        DataSaver.save(DoctorDatabase.getInstance());
        DataSaver.save(PatientDatabase.getInstance());
    }
    //return -1 if failed
    //return ids if succeeded
    public static int make_appointment(int patient_id, int doctor_id, Date time_slot){
        if(checkStatus(patient_id,doctor_id,time_slot)!=-1){
            return -1;
        }
        Date start_time=time_slot;
        Date end_time=new Date(start_time.getTime()+(1000*60*60-1));
        Appointment a=new Appointment(patient_id,doctor_id,start_time,end_time);
        AppointmentDatabase.addAppointment(a);
        AppointmentService event = new AppointmentService(a.getId());
        try{
            //add to the doctor
            ((Appointable)(DoctorDatabase.findDoctorById(doctor_id))).fillSchedule((DoctorAppointmentService)event);
            DataSaver.save(DoctorDatabase.getInstance());
            //add to the patient
            ((Appointable)(PatientDatabase.findPatientById(patient_id))).fillSchedule((PatientAppointmentService)event);
            DataSaver.save(PatientDatabase.getInstance());
        }
        catch(Exception e){
            cancel_appointment(a.getId());
            return -1;
        }
        return a.getId();
    }

}
