package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

public class PatientLoginViewActivity extends AppCompatActivity implements LoginView {
    private LoginPresenter p;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Back");
        setContentView(R.layout.activity_patient_login);
        p=new LoginPresenter(this,AccountManager.getInstance());
    }
    @Override
    public String getUsernameInput(){
        EditText usernameEditText = (EditText) findViewById(R.id.patientUsername);
        String username = usernameEditText.getText().toString();
        return username;
    }
    @Override
    public String getPasswordInput(){
        EditText passwordEditText = (EditText) findViewById(R.id.patientPassword);
        String password=passwordEditText.getText().toString();
        return password;
    }
    @Override
    public void moveLoggedinPage(){
        Intent intent = new Intent(this, LoggedInPatientActivity.class);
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
        p.login(false);
    }

    @Override
    public void openSignup(View view) {
        Intent intent = new Intent(this, PatientSignupActivity.class);
        startActivity(intent);
    }
}