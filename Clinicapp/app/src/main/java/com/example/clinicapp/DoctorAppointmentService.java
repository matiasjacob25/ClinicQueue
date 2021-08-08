
package com.example.clinicapp;

import java.util.Date;

public interface DoctorAppointmentService {
    public Patient getPatient();
    public Date getStartTime();
    public Date getEndTime();
    public int getId();
}

