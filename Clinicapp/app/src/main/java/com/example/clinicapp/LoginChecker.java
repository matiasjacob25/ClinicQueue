package com.example.clinicapp;

public interface LoginChecker {
    User login(String username, String signup);  //return null if login fails
}
