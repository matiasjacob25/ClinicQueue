package com.example.clinicapp;

import java.util.Date;

public class DoctorAppointmentService extends AppointmentService {
    private Patient patient;

    public DoctorAppointmentService(Date start, Date end){
        super(start, end);
    }
}
