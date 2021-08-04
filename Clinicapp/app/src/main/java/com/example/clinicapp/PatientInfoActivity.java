package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;

import java.util.Date;

public class PatientInfoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_info);
        Intent intent = getIntent();

        Bundle bundle=intent.getExtras();
        int patient_id = (int)bundle.get("ID");
        Patient p = PatientDatabase.findPatientById(patient_id);
        //display patient information

        String patientName = p.getPatientName();
        String patientBday =  p.getPatientBday().toString();
        int patientAge = p.getPatientAge();
        String patientGender = p.getPatientGender().toString();



        //TextView textViewName = new TextView(DoctorLoginActivity.this);
        //textViewName.setText(patientName);

        //TextView textViewBday = new TextView(DoctorLoginActivity.this);
        //textViewBday.setText(patientBday);

        //TextView textViewAge = new TextView(DoctorLoginActivity.this);
        //textViewAge.setText(patientAge);

        //TextView textViewGender = new TextView(DoctorLoginActivity.this);
        //textViewGender.setText(patientGender);

        TextView textViewName = (TextView)findViewById(R.id.PatientName);
        textViewName.setText(patientName);
        textViewName.setTextColor(Color.parseColor("#333333"));

        TextView textViewBday = (TextView)findViewById(R.id.BdayInfo);
        textViewName.setText(patientBday);
        textViewName.setTextColor(Color.parseColor("#333333"));

        TextView textViewAge = (TextView)findViewById(R.id.AgeInfo);
        textViewName.setText(((Integer)patientAge).toString());
        textViewName.setTextColor(Color.parseColor("#333333"));

        TextView textViewGender = (TextView)findViewById(R.id.GenderInfo);
        textViewName.setText(patientGender);
        textViewName.setTextColor(Color.parseColor("#333333"));

        /*
        textViewName.setPadding(10,10,10,10);
        textViewName.setTextColor(Color.parseColor("#566EF0"));
        textViewName.setGravity(1);

        textViewBday.setPadding(10,10,10,10);
        textViewBday.setTextColor(Color.parseColor("#566EF0"));
        textViewBday.setGravity(1);

        textViewAge.setPadding(10,10,10,10);
        textViewAge.setTextColor(Color.parseColor("#566EF0"));
        textViewAge.setGravity(1);

        textViewGender.setPadding(10,10,10,10);
        textViewGender.setTextColor(Color.parseColor("#566EF0"));
        textViewGender.setGravity(1);
        */


        
    }
}