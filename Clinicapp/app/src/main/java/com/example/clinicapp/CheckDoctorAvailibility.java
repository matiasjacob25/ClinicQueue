package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class CheckDoctorAvailibility extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_check_doctor_availibility);

        // find the patient
        Patient curPatient = (Patient) AccountManager.obtainCurrentUser();

        // add a welcome message for the logged in user
        TextView loginInfo = (TextView) findViewById(R.id.patientLoginInfo);
        loginInfo.setText("Hi, " + curPatient.getUsername());
        loginInfo.setTextColor(Color.parseColor("#333333"));

        // get the Doctor's id from the previos Activity
        Intent intent = getIntent();
        Bundle bundle = intent.getExtras();

        int did = -1;
        if (bundle != null) {
            did = (int) bundle.get("ID");
        }

        // find the Doctor from the id
        Doctor curDoctor = (Doctor) DoctorDatabase.findDoctorById(did);
        String doctorName = curDoctor.getName();

        // add the doctor's name to the ui
        TextView doctorInfo = (TextView) findViewById(R.id.checkDoctorName);
        doctorInfo.setText(doctorName);




        // tell the Patient that they booked the appointment and add the appointment to both
        Button button = (Button) findViewById(R.id.buttonBookAppointment);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showBookedMessage();
            }
        });
    }

    public void showBookedMessage() {
        Context context = getApplicationContext();
        CharSequence m = "Thank you. Your appointment has been booked";
        int duration = Toast.LENGTH_LONG;
        Toast toast = Toast.makeText(context, m, duration);
        toast.show();
    }


}