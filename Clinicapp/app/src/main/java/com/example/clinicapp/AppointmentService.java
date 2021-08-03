package com.example.clinicapp;

import java.util.Date;

public abstract class AppointmentService {
    private Date startTime;
    private Date endTime;

    public AppointmentService(Date start, Date end){
        this.startTime = start;
        this.endTime = end;
    }
}