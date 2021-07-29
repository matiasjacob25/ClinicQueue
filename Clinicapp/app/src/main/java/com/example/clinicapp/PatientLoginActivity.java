package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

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
        Patient correctCredentials = (Patient) ((LoginChecker)PatientDatabase.getInstance()).login(username, password);

        // if the entered username and password are correct log in as Patient ow show error msg
        if (correctCredentials != null) {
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