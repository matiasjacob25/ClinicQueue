package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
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
        // create new Intent after signing up to go back to Log in page
        Intent intent = new Intent(this, PatientLoginActivity.class);

        //add patient to the database
        EditText fullNameEditText = (EditText) findViewById(R.id.patientName);
        String fullName = fullNameEditText.getText().toString();

        EditText usernameEditText = (EditText) findViewById(R.id.patientSignupUsername);
        String username = usernameEditText.getText().toString();

        EditText passwordEditText = (EditText) findViewById(R.id.patientSignupPassword);
        String password = passwordEditText.getText().toString();

        // have the gender
        //String gender = getGender(view);

        // create the new Patient
        Patient newPatient = new Patient(username, password, username+"name");

        // check if the user can sign up
        boolean checkAndAddPatient = ((SignupProcessor) PatientDatabase.getInstance()).signup(newPatient);

        if(checkAndAddPatient){
            // return to the Patient Login page
            Button patientButton = (Button) findViewById(R.id.buttonPatientSignup);
            startActivity(intent);
        }
        else{
            //when signup is failed bc the username is already in use

            // password rules??????

            Context context = getApplicationContext();
            CharSequence m = "A patient with given username already exists";
            int duration = Toast.LENGTH_LONG;
            Toast toast = Toast.makeText(context, m, duration);
            toast.show();
        }
    }

    @Override
    public void openLoginActivity(View view) {
        Intent intent = new Intent(this, PatientLoginActivity.class);
        startActivity(intent);
    }

}