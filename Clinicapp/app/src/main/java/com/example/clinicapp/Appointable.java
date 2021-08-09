package com.example.clinicapp;

import java.io.Serializable;
import java.util.List;

public interface Appointable<T> {
    //fill schedule, expected to raise exception when error occurs
    public void fillSchedule(T a) throws Exception;
    //set the appointment as a past event
    public void endSchedule(T a);
    public List<T> getUpcomingAppointments();
    public List<T> getCancelledAppointments();
    public List<T> getPastAppointments();
    public void cancelSchedule(T a);
}
