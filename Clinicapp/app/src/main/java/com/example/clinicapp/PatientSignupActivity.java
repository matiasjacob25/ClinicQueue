package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.snackbar.Snackbar;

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
        picker.getDatePicker().setMaxDate(System.currentTimeMillis());
        picker.show();
        RadioGroup view=(RadioGroup)findViewById(R.id.radioGroup2);
        view.check(R.id.radioButtonMale);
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
    void empty(String s){
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(s+" can not be empty").setTitle("aa");
        builder.create();
    }
    @Override
    public void addUser(View view) {
        // create new Intent after signing up to go back to Log in page
        Intent intent = new Intent(this, PatientLoginActivity.class);

        try {
            EditText fullNameEditText = (EditText) findViewById(R.id.patientName);
            String fullName = fullNameEditText.getText().toString();
            if(fullName.isEmpty()){
                empty("Name");
                return;
            }
            TextView birthdayDate = (TextView) findViewById(R.id.editTextDate);
            String dobPatient = birthdayDate.getText().toString();
            if(!dobPatient.contains("/")){
                empty("Date");
                return;
            }

            // check if the user used . or / while entering their birthday
            String[] dates = dobPatient.split("/");

            int month = Integer.parseInt(dates[0]);
            int day = Integer.parseInt(dates[1]);
            int year = Integer.parseInt(dates[2]);

            // change the month and year to suit it to the Date class since it starts from 0 and 1900
            month = month - 1;
            year = year - 1900;

            // get username and the password
            EditText usernameEditText = (EditText) findViewById(R.id.patientSignupUsername);
            String username = usernameEditText.getText().toString();
            if(username.isEmpty()){
                empty("Username");
                return;
            }

            EditText passwordEditText = (EditText) findViewById(R.id.patientSignupPassword);
            String password = passwordEditText.getText().toString();
            if(password.isEmpty()){
                empty("Password");
                return;
            }

            // create the gender
            Gender gender = new Gender(getGender(view));

            // create the new Patient
            Patient newPatient = new Patient(username, password, fullName, new Date(year, month, day), gender);

            // check if the user can sign up
            boolean checkAndAddPatient = ((SignupProcessor) PatientDatabase.getInstance()).signup(newPatient);

            if (checkAndAddPatient) {
                // return to the Patient Login page
                Button patientButton = (Button) findViewById(R.id.buttonPatientSignup);
                startActivity(intent);
            } else {
                Context context = getApplicationContext();
                CharSequence m = "A patient with given username already exists";
                int duration = Toast.LENGTH_LONG;
                Toast toast = Toast.makeText(context, m, duration);
                toast.setGravity(Gravity.TOP| Gravity.CENTER_HORIZONTAL, 0, 0);
                toast.show();
            }
        }
        catch(Exception e){
            Context context = getApplicationContext();
            CharSequence m = "Invalid inputs";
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