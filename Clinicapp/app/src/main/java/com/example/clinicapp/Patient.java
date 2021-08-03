package com.example.clinicapp;

import java.io.Serializable;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Patient extends User implements Appointable<PatientAppointmentService>, Serializable {
    private int age;
    private Date birthday;
    private Gender gender;
    private Schedule<PatientAppointmentService> Appointments;
    private Set<Integer> doctorsSeen;

    Patient(String username, String password, String name, int age, Date birthday, Gender gender){
        super(username,password, name);
        this.age = age;
        this.birthday = birthday;
        this.gender = gender;
        Appointments = new Schedule(this);
        doctorsSeen=new HashSet<>();
    }

    public String get_patient_name() {
        return getName();
    }

    public int get_patient_age() {
        return age;
    }

    public Date get_patient_bday() {
        return birthday;
    }

    public Gender get_patient_gender() {
        return gender;
    }

    @Override
    public void fillSchedule(PatientAppointmentService a){
        //I only added basic stuffs so modify it later
        boolean success=Appointments.add_appointment(a);
        //if success==false, raise error
    }
    //will be called from Schedule class
    @Override
    public void endSchedule(PatientAppointmentService a){
        doctorsSeen.add(a.getDoctor().getId());
        DataSaver.save(PatientDatabase.getInstance());
    }
    public List<PatientAppointmentService> getUpcomingAppointments(){
        return Appointments.getUpcomingAppointment();
    }
}
