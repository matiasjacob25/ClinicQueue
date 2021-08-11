package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

public class DoctorLoginViewActivity extends AppCompatActivity implements LoginView {
    private LoginPresenter p;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Back");
        setContentView(R.layout.activity_doctor_login);
        p=new LoginPresenter(this,AccountManager.getInstance());
    }

    @Override
    public String getUsernameInput(){
        EditText usernameEditText = (EditText) findViewById(R.id.doctorUsername);
        String usernameInput = usernameEditText.getText().toString();
        return usernameInput;
    }
    @Override
    public String getPasswordInput(){
        EditText passwordEditText = (EditText) findViewById(R.id.doctorPassword);
        String passwordInput = passwordEditText.getText().toString();
        return passwordInput;
    }
    @Override
    public void moveLoggedinPage(){
        Intent intent = new Intent(this, LoggedInDoctorActivity.class);
        startActivity(intent);
    }
    @Override
    public void displayWrong(){
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("Wrong email or password. Please try again").setTitle("LoginView failed");
        builder.setPositiveButton("OK",null);
        builder.show();
    }
    @Override
    public void login(View view) {
        p.login(true);
    }

    @Override
    public void openSignup(View view) {
        Intent intent = new Intent(this, DoctorSignupActivity.class);
        startActivity(intent);
    }
}