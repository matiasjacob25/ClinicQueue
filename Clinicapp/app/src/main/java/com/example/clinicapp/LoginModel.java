package com.example.clinicapp;

interface LoginModel {
    public boolean isPatientFound(String username, String password);
    public boolean isDoctorFound(String username, String password);
}
