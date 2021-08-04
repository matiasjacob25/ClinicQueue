package com.example.clinicapp;

public abstract class Filter {
    int typeId;

    public abstract boolean match(User a);  //must check the class of a
}
