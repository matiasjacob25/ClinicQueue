package com.example.clinicapp;

public class SpecializationFilter extends Filter{
    int genderID;
    String gender;

    //Choose between the two constructor options
    public SpecializationFilter(String gender) {
        this.gender = gender;
    }
    public SpecializationFilter(int genderID) {
        this.genderID = genderID;
    }

    @Override
    public boolean match(User d) {
        //Do we want to restrict this to Doctors only?
        d.



        return false;
    }
}
