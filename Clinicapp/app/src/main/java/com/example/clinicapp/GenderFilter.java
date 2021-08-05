package com.example.clinicapp;

public class GenderFilter extends Filter {

    //Choose between the two constructor options
    public GenderFilter(String spec) {
        this.filterTypeID = Gender.getInstance().get_type_id(spec);
    }
    public GenderFilter(int genderFilterType) {
        this.filterTypeID = genderFilterType;
    }

    //Implementation relies on gender id rather than gender string
    @Override
    public boolean match(User user) {
        if (user instanceof Doctor) {
            Doctor d = (Doctor)user;
            if (d.getGender().type_id == filterTypeID){
                return true;
            }
        }
        return false;
    }
}
