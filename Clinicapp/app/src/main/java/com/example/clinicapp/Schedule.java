package com.example.clinicapp;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.TreeSet;

public class Schedule<T> implements Serializable {
    private static final long serialVersionUID = -895688722400170089L;
    private TreeSet<T> past;
    private TreeSet<T> cancelled;
    private TreeSet<T> upcoming;
    private Appointable parent;
    Schedule(Appointable a){
        parent=a;
        past=new TreeSet<>();
        upcoming=new TreeSet<>();
        cancelled=new TreeSet<>();
    }
    private void update(){  //move past events from upcoming to past
        Date currTime = new Date(System.currentTimeMillis());
        while(!upcoming.isEmpty()){
            AppointmentService A=(AppointmentService)upcoming.first();
            if(A.getEndTime().before(currTime)){
                past.add((T)A);
                upcoming.remove((T)A);
                parent.endSchedule((T)A);
            }
            else{
                break;
            }
        }
    }
    private boolean check_availability(Date startime, Date endtime){
        //if the specified time is available
        //!!!!!!!!!!!!!!!!!must be revised later!!!!!!!!!!!!!!!!!!!
        //haven't implemented yet
        return true;
    }
    public boolean add_appointment(T a){ //return false if appointment failed
        if(!check_availability(((AppointmentService)a).getStartTime(),((AppointmentService)a).getEndTime()))return false;
        upcoming.add((T)a);
        update();
        return true;
    }
    public void cancel_appointment(T a){
        if(cancelled==null){
            cancelled=new TreeSet<>();
        }
        if(past.contains(a)){
            cancelled.add(a);
            past.remove(a);
        }
        if(upcoming.contains(a)){
            cancelled.add(a);
            upcoming.remove(a);
        }
    }
    public List<T> getUpcomingAppointment(){
        update();
        return new ArrayList<>(upcoming);
    }
    public List<T> getPastAppointment(){
        update();
        return new ArrayList<>(past);
    }
    public List<T> getCancelledAppointment(){
        update();
        return new ArrayList<>(cancelled);
    }
    //-1: available for booking
    //-2: time is past
    //>=0: patient id
    public int checkStatus(Date a){  //return -1 iff available for booking, return -2 if time is past, return id otherwise
        Date currTime = new Date(System.currentTimeMillis());
        if(currTime.after(a)){
            return -2;
        }
        for(T it:upcoming){
            AppointmentService el=(AppointmentService)it;
            if(el.getStartTime().compareTo(a)<=0&&a.compareTo(el.getEndTime())<=0){
                return el.getPatient().getId();  //solid design notice
            }
            if(a.compareTo(el.getStartTime())<0)break;
        }
        return -1;
    }
}
