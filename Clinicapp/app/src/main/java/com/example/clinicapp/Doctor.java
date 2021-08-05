package com.example.clinicapp;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Doctor extends User implements Appointable<DoctorAppointmentService>, Serializable {
    private static final long serialVersionUID = -7955893676026300805L;
    private Gender gender;
    private Specialization specialization;
    private Schedule<DoctorAppointmentService> weeklyAvailability;  // AppointmentService is an abstract class
                                            // DoctorAppointmentService class extends AppointmentService consists of: [startTime, endTime], Patient
                                            // PatientAppointmentService class extends AppointmentService consists of: [startTime, endTime], Doctor
    private Set<Integer> seenPatients;

    public Doctor(String username, String password, String name, Gender gender, Specialization specialization) {  //please modify it
        super(username, password, name);  //call super
        this.gender = gender;
        this.specialization = specialization;
        weeklyAvailability = new Schedule(this);
        seenPatients = new HashSet<Integer>();
    }

    // [To-Do] weekly availabilities
    private void fillDoctorSchedule(DoctorAppointmentService newAppointment){
        // when Patient tries to book an appointment with a Doctor, call this method
        // if appointment (aka time slot) does not exist in Doctor's booked, add the appointment to booked
        // otherwise, throw an exception
        boolean success= weeklyAvailability.add_appointment(newAppointment);
    }
    @Override
    public void fillSchedule(DoctorAppointmentService a){
        fillDoctorSchedule(a);
    }


    // [To-Do] get_patient_info method

    //Edit by Koichi: I have copied part of your code to Schedule class
    // [To-Do] fill seenPatients
    /*public void fillSeenPatients(){
        SimpleDateFormat format = new SimpleDateFormat("E MMM dd HH:mm:ss z yyyy"); // subject to change according to team
        Date currTime = new Date(System.currentTimeMillis());
        for(DoctorAppointmentService currPatient : bookedPatients){
            Patient thisPatient = currPatient.getPatient();
            if(thisPatient.getEndTime().after(currTime)){
                seenPatients.add(thisPatient);
            }
        }
    }*/

    //will be called from Schedule class
    @Override
    public void endSchedule(DoctorAppointmentService a){
        seenPatients.add(a.getPatient().getId());
        DataSaver.save(DoctorDatabase.getInstance());
    }

    //
    public List<DoctorAppointmentService> getUpcomingAppointments(){
        return weeklyAvailability.getUpcomingAppointment();
    }

    //Getters to track doctors that satisfy filters
    public Gender getGender(){
        return gender;
    }
    public Specialization getSpecialization(){
        return specialization;
    }
    //return -2: iff time has passed
    //return -1: iff available for booking
    //return patient id: otherwise
    public int checkStatus(Date timeslot){
        return weeklyAvailability.checkStatus(timeslot);
    }
}
