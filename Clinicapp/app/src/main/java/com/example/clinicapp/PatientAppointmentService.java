package com.example.clinicapp;

import java.util.Date;

public interface PatientAppointmentService {
    public Doctor getDoctor();
    public Date getStartTime();
    public Date getEndTime();
}
