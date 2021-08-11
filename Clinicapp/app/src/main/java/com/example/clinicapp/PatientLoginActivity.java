package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

public class PatientLoginActivity extends AppCompatActivity implements Login {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Back");
        setContentView(R.layout.activity_patient_login);
    }

    @Override
    public void login(View view) {
        // get username and password inputs
        EditText usernameEditText = (EditText) findViewById(R.id.patientUsername);
        String username = usernameEditText.getText().toString();

        EditText passwordEditText = (EditText) findViewById(R.id.patientPassword);
        String password = passwordEditText.getText().toString();

        // check if the user exists
        boolean correctCredentials = AccountManager.loginAsPatient(username,password);

        // if the entered username and password are correct log in as Patient ow show error msg
        if (correctCredentials) {
            Intent intent = new Intent(this, LoggedInPatientActivity.class);
            startActivity(intent);
        } else {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Wrong email or password. Please try again").setTitle("Login failed");
            builder.setPositiveButton("OK",null);
            builder.show();
        }
    }

    @Override
    public void openSignup(View view) {
        Intent intent = new Intent(this, PatientSignupActivity.class);
        startActivity(intent);
    }
}