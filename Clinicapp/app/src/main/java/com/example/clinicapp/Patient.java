package com.example.clinicapp;

import java.util.Date;

public class Patient extends User {
    private String name;
    private int age;
    private Date birthday;
    private Gender gender;
    private Appointment[] prevAppointments;
    private Appointment[] upcomingAppointments;
    private Doctor[] doctorsSeen;

    Patient(String username, String password, String name, int age, Date birthday, Gender gender){
        super(username,password);
        this.name = name;
        this.age = age;
        this.birthday = birthday;
        this.gender = gender;
    }

    public String get_patient_name() {
        return name;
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
}
