package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Calendar;
import java.util.Date;

public class PatientSignupActivity extends AppCompatActivity implements SignUp {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Back");
        setContentView(R.layout.activity_patient_signup);
        TextView birthdayDate=(TextView)findViewById(R.id.editTextDate);
        birthdayDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calendarViewer(birthdayDate);
            }
        });
    }
    private void calendarViewer(TextView birthdayDate){
        final Calendar cldr = Calendar.getInstance();
        int day = cldr.get(Calendar.DAY_OF_MONTH);
        int month = cldr.get(Calendar.MONTH);
        int year = cldr.get(Calendar.YEAR);
        DatePickerDialog picker = new DatePickerDialog(this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int day) {
                        birthdayDate.setText(day + "/" + (month + 1) + "/" + year);
                    }
                }, year, month, day);
        picker.show();
    }
    // for now gender selection
    @Override
    public String getGender(View view2) {
        //Gender gender;
        String gender = null;
        RadioGroup view=(RadioGroup)findViewById(R.id.radioGroup2);

        switch(view.getCheckedRadioButtonId()) {
            case R.id.radioButtonMale:
                    gender = "Male";
                break;
            case R.id.radioButtonFemale:
                    gender = "Female";
                break;
            case R.id.radioButtonOther:
                    gender = "Other";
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

        // get the birthday
        TextView birthdayDate = (TextView) findViewById(R.id.editTextDate);
        String dobPatient = birthdayDate.getText().toString();


        // check if the user used . or / while entering their birthday
        String[] dates = null;
        if (dobPatient.contains("/")) {
            dates = dobPatient.split("/");
        } else if (dobPatient.contains(".")){
            dates = dobPatient.split(".");
        } else {
            Context context = getApplicationContext();
            CharSequence m = "Please use a valid birthday format";
            int duration = Toast.LENGTH_LONG;
            Toast toast = Toast.makeText(context, m, duration);
            toast.show();
            Intent i = new Intent(this, PatientSignupActivity.class);
            startActivity(i);
        }
        int month = Integer.parseInt(dates[0]);
        int day = Integer.parseInt(dates[1]);
        int year = Integer.parseInt(dates[2]);

        // change the month and year to suit it to the Date class since it starts from 0 and 1900
        month = month - 1;
        year = year - 1900;

        // then calculate the age

        // get username and the password
        EditText usernameEditText = (EditText) findViewById(R.id.patientSignupUsername);
        String username = usernameEditText.getText().toString();

        EditText passwordEditText = (EditText) findViewById(R.id.patientSignupPassword);
        String password = passwordEditText.getText().toString();

        // create the gender
        Gender gender = new Gender(getGender(view));

        // create the new Patient
        Patient newPatient = new Patient(username, password, fullName, 14, new Date(year,month,day),gender);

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