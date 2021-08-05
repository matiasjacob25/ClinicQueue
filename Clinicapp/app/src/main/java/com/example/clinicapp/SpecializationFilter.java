package com.example.clinicapp;

public class SpecializationFilter extends Filter{

    //Choose between the two constructor options
    public SpecializationFilter(String spec) {
        filterTypeID=Specialization.getInstance().get_type_id(spec);
    }
    public SpecializationFilter(int specFilterType) {
        filterTypeID = specFilterType;
    }

    //Implementation relies on Specialization id rather than Specialization string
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
