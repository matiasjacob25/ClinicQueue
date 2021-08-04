package com.example.clinicapp;

public class GenderFilter extends Filter {
    String gender;

    //Choose between the two constructor options
    public GenderFilter(String spec) {
        this.gender = gender;
    }
    public GenderFilter(int genderFilterType) {
        this.filterTypeID = genderFilterType;
    }

    //Implementation relies on gender id rather than gender string
    @Override
    public boolean match(User user) {
        if (user instanceof Doctor) {
            Doctor d = (Doctor)user;
            if (d.getSpecialization().type_id == filterTypeID){
                return true;
            }
        }
        return false;
    }
}
