package com.example.clinicapp;

import android.view.View;

public interface Login {
    public abstract boolean validate(String email, String password);
    public abstract void login(View view);
    public abstract void openSignup(View view);
}
