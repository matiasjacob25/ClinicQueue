package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

public class PatientSignupActivity extends AppCompatActivity implements SignUp {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_signup);
    }

    // for now gender selection
    @Override
    public String getGender(View view) {
        //Gender gender;
        String gender = null;

        boolean checked = ((RadioButton) view).isChecked();

        switch(view.getId()) {
            case R.id.radioButtonMale:
                if(checked) {
                    gender = "Male";
                }
                break;
            case R.id.radioButtonFemale:
                if(checked) {
                    gender = "Female";
                }
                break;
            case R.id.radioButtonOther:
                if(checked) {
                    gender = "Other";
                }
                break;
        }
        return gender;
    }

    @Override
    public void addUser(View view) {
        Intent intent = new Intent(this, PatientLoginActivity.class);

        //add patient to the database
        EditText fullNameEditText = (EditText) findViewById(R.id.editTextFullName);
        String fullName = fullNameEditText.getText().toString();

        EditText emailEditText = (EditText) findViewById(R.id.editTextTextEmailAddress);
        String username = emailEditText.getText().toString();

        EditText passwordEditText = (EditText) findViewById(R.id.editTextTextPassword);
        String password = passwordEditText.getText().toString();

        // have the gender
        //String gender = getGender(view);

        Patient newPatient = new Patient(username, password);
        boolean success = PatientDatabase.getInstance().signup(newPatient);
        if(success){
            //pass the new Patient to the database
            Button patientButton = (Button) findViewById(R.id.buttonSignup);
            startActivity(intent);
        }
        else{
            //when signup is failed

        }
    }

    @Override
    public void openLoginActivity(View view) {
        Intent intent = new Intent(this, PatientLoginActivity.class);
        startActivity(intent);
    }

}