package com.example.clinicapp;

public abstract class Filter {
    int filterTypeID;

    public abstract boolean match(User a);  //must check the class of a
}
