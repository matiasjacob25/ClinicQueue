package com.example.clinicapp;

import java.util.Date;

public interface PatientAppointmentService {
    public Patient getPatient();
    public Date getStartTime();
    public Date getEndTime();
}
