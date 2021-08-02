package com.example.clinicapp;

public class Patient extends User {
    private String name;
    private int age;
    private Date birthday;
    private Gender gender;
    private Appointment[] prevAppointments;
    private Appointment[] upcomingAppointments;
    private Doctor[] doctorsSeen;

    public Patient(String username, String password, String name, int age, Date birthday, Gender gender){
        super(username,password);
        this.name = name;
        this.age = age;
        this.birthday = birthday;
        this.gender = gender;


    }
}
