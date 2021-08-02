package com.example.clinicapp;

import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;

public class Doctor extends User{
    private String name;
    private Gender gender;
    private Specialization specialization;
    private Set<DoctorAppointmentService> bookedPatients;  // AppointmentService is an abstract class
                                            // DoctorAppointmentService class extends AppointmentService consists of: [startTime, endTime], Patient
                                            // PatientAppointmentService class extends AppointmentService consists of: [startTime, endTime], Doctor
    private Set<Patient> seenPatients;

    public Doctor(String username, String password, String name, Gender gender, Specialization specialization) {  //please modify it
        super(username, password);  //call super
        this.name = name;
        this.gender = gender;
        this.specialization = specialization;
        bookedPatients = new LinkedHashSet<Appointment>();
        seenPatients = new LinkedHashSet<Patient>();
    }

    // [To-Do] weekly availabilities
    public void fillDoctorSchedule(Appointment newAppointment){
        // when Patient tries to book an appointment with a Doctor, call this method
        // if appointment (aka time slot) does not exist in Doctor's booked, add the appointment to booked
        // otherwise, throw an exception
    }

    // [To-Do] get_patient_info method

    // [To-Do] fill seenPatients
    public void fillSeenPatients(){
        SimpleDateFormat format = new SimpleDateFormat("E MMM dd HH:mm:ss z yyyy"); // subject to change according to team
        Date currTime = new Date(System.currentTimeMillis());
        for(DoctorAppointmentService currPatient : bookedPatients){
            Patient thisPatient = currPatient.getPatient();
            if(thisPatient.getEndTime().after(currTime)){
                seenPatients.add(thisPatient);
            }
        }
    }

    // getters and setters
    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }


}
