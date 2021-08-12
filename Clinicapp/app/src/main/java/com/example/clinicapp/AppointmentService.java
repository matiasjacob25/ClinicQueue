package com.example.clinicapp;

import java.io.Serializable;
import java.util.Date;

public class AppointmentService implements Serializable, Comparable<AppointmentService>, DoctorAppointmentService,PatientAppointmentService {
    private int appointment_id;
    private static final long serialVersionUID = -5437610945421393922L;
    public AppointmentService(int appointment_id){
        this.appointment_id=appointment_id;
    }
    public int getAppointmentId() {
        return appointment_id;
    }
    private Appointment getInstance(){
        return AppointmentDatabase.findAppointmentById(appointment_id);
    }
    public int getId(){
        return appointment_id;
    }
    public Patient getPatient(){
        return getInstance().getPatient();
    }
    public Doctor getDoctor(){
        return getInstance().getDoctor();
    }
    public Date getStartTime(){
        return getInstance().getStartTime();
    }
    public Date getEndTime(){
        return getInstance().getEndTime();
    }
    @Override
    public boolean equals(Object a){
        if(a==null)return false;
        if(getClass()!=a.getClass())return false;
        return appointment_id==((AppointmentService)a).appointment_id;
    }
    @Override
    public int hashCode(){
        return appointment_id;
    }
    @Override
    public int compareTo(AppointmentService a){
        Date f=getStartTime();
        Date s=a.getStartTime();
        if(f==s){
            return ((Integer)this.appointment_id).compareTo(a.getAppointmentId());
        }
        return f.compareTo(s);
    }
    @Override
    public String toString(){
        Date a =getStartTime();
        int year=a.getYear()+1900;
        int month=a.getMonth()+1;
        int day=a.getDate();
        int hour=a.getHours();
        return day+"/"+month+"/"+year+", "+hour+":00 - "+(hour+1)+":00";
    }
}
