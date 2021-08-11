package com.example.clinicapp;

import android.app.AlertDialog;
import android.content.Intent;
import android.view.View;
import android.widget.EditText;

public interface LoginView {
    public abstract void login(View view);
    public abstract void openSignup(View view);
    public String getUsernameInput();
    public String getPasswordInput();
    public void moveLoggedinPage();
    public void displayWrong();
}
