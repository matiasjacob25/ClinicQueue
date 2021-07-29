package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

public class DoctorLoginActivity extends AppCompatActivity implements Login {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_login);
    }

    @Override
    public boolean validate(String email, String password) {
        //get doctor database

        // iterate through database or search key
            /*
            if (email == x && password == y) {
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
        Intent intent = new Intent(this, DoctorSignupActivity.class);
        startActivity(intent);
    }
}