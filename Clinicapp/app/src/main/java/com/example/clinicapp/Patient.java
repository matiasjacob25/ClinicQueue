package com.example.clinicapp;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Patient extends User implements Appointable<PatientAppointmentService>, Serializable {
    private static final long serialVersionUID = -5647326180592126150L;
    private Date birthday;
    private Gender gender;
    private Schedule<PatientAppointmentService> Appointments;
    private Set<Integer> doctorsSeen;

    Patient(String username, String password, String name, Date birthday, Gender gender){
        super(username,password, name);
        this.birthday = birthday;
        this.gender = gender;
        Appointments = new Schedule(this);
        doctorsSeen=new HashSet<>();
    }

    public String getPatientName() {
        return getName();
    }

    public int getPatientAge() {  //need to debug
        Calendar dob = Calendar.getInstance();
        Calendar today = Calendar.getInstance();
        dob.set(birthday.getYear()+1900, birthday.getMonth()+1, birthday.getDate());
        int age = today.get(Calendar.YEAR) - dob.get(Calendar.YEAR);
        if (today.get(Calendar.DAY_OF_YEAR) < dob.get(Calendar.DAY_OF_YEAR))age--;
        return age;
    }

    public Date getPatientBday() {
        return birthday;
    }

    public Gender getPatientGender() {
        return gender;
    }
    
    public Set<Integer> getDoctorsSeen() {
        return doctorsSeen;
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
    @Override
    public List<PatientAppointmentService> getUpcomingAppointments(){
        return Appointments.getUpcomingAppointment();
    }
    @Override
    public List<PatientAppointmentService> getCancelledAppointments(){
        return Appointments.getCancelledAppointment();
    }
    @Override
    public List<PatientAppointmentService> getPastAppointments(){
        return Appointments.getPastAppointment();
    }
    //return -2: iff time has passed
    //return -1: iff available for booking
    //return patient id: otherwise
    public int checkStatus(Date timeslot){
        return Appointments.checkStatus(timeslot);
    }

    @Override
    public void cancelSchedule(PatientAppointmentService a){
        Appointments.cancel_appointment(a);
    }

}
