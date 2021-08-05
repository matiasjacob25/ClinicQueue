package com.example.clinicapp;

import java.io.Serializable;

public interface Appointable<T> {
    //fill schedule, expected to raise exception when error occurs
    public void fillSchedule(T a);
    //set the appointment as a past event
    public void endSchedule(T a);
}
