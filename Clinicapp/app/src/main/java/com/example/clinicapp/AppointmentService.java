package com.example.clinicapp;

import java.io.Serializable;
import java.util.Date;

public class AppointmentService implements Serializable {
    int appointment_id;
    public AppointmentService(int appointment_id){
        this.appointment_id=appointment_id;
    }
    private Appointment getInstance(){
        return AppointmentDatabase.findAppointmentById(appointment_id);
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
        return getInstance().getEndTime;
    }
}