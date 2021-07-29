package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class PatientLoginActivity extends AppCompatActivity implements Login {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_login);
    }

    @Override
    public boolean validate(String email, String password) {
        //get patient from the patient database
        /*
        if (patient does not exist) {
            return false;
        }
         */

        // ow get the info from the patient
        //String patientEmail = patient.getEmail();
        //String patientPassword = patient.getPassword();

        // iterate through database or search key
            /*
            if (email == patientEmail && password == patientPassword) {
                return true;
            }
            */

        // for now use admin
        if (email == "onurozkanapp@gmail.com" && password == "123456") {
            return true;
        }
        return false;
    }

    @Override
    public void login(View view) {
        //validate and log in
        EditText emailEditText = (EditText) findViewById(R.id.editTextTextEmailAddress);
        String emailInput = emailEditText.getText().toString();

        EditText passwordEditText = (EditText) findViewById(R.id.editTextTextPassword);
        String passwordInput = passwordEditText.getText().toString();

        // maybe pass the database?
        boolean correctCredentials = validate(emailInput, passwordInput);

        if (correctCredentials) {
            //Intent intent = new Intent(this, LoggedInPatientActivity.class);
            //startActivity(intent);
        } else {
            Context context = getApplicationContext();
            CharSequence m = "Wrong email or password Please try again";
            int duration = Toast.LENGTH_LONG;
            Toast toast = Toast.makeText(context, m, duration);
            toast.show();
        }
    }

    @Override
    public void openSignup(View view) {
        Intent intent = new Intent(this, PatientSignupActivity.class);
        startActivity(intent);
    }
}