package com.example.clinicapp;

import java.io.Serializable;
import java.util.Date;

public class Appointment extends Id implements Serializable{
    private static final long serialVersionUID = -6705218821392805996L;
    private int patient;
    private int doctor;
    private Date startTime;
    private Date endTime;
    Appointment(int patient_id, int doctor_id, Date startTime, Date endTime){
        super();
        this.patient=patient_id;
        this.doctor=doctor_id;
        this.startTime=startTime;
        this.endTime=endTime;
    }
    public Patient getPatient(){
        return PatientDatabase.findPatientById(patient);
    }
    public Doctor getDoctor(){
        return DoctorDatabase.findDoctorById(doctor);
    }
    public Date getStartTime(){
        return startTime;
    }
    public Date getEndTime(){
        return endTime;
    }
}
