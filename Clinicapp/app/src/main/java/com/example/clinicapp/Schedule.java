package com.example.clinicapp;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.TreeSet;

public class Schedule<T> implements Serializable {
    private TreeSet<T> past;
    private TreeSet<T> upcoming;
    private Appointable parent;
    Schedule(Appointable a){
        parent=a;
        past=new TreeSet<>();
        upcoming=new TreeSet<>();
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
    public List<T> getUpcomingAppointment(){
        update();
        return new ArrayList<>(upcoming);
    }
    public List<T> getPastAppointment(){
        update();
        return new ArrayList<>(past);
    }
}
