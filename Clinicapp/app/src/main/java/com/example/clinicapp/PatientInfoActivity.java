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

        // get Patient id
        Intent intent = getIntent();
        Bundle bundle=intent.getExtras();
        int patient_id = (int) bundle.get("ID");

        // then find the Patient from the id
        Patient p = PatientDatabase.findPatientById(patient_id);

        // get Patient's info
        String patientName = p.getPatientName();
        String patientBday =  p.getPatientBday().toString();
        int patientAge = p.getPatientAge();
        String patientGender = p.getPatientGender().toString();

        // Patient info
        TextView textViewName = (TextView) findViewById(R.id.PatientName);
        textViewName.setText(patientName);
        textViewName.setTextColor(Color.parseColor("#222222"));

        TextView textViewBday = (TextView) findViewById(R.id.DateOfBirthInfo);
        textViewBday.setText(patientBday);
        textViewBday.setTextColor(Color.parseColor("#333333"));

        TextView textViewAge = (TextView) findViewById(R.id.AgeInfo);
        textViewAge.setText(((Integer)patientAge).toString());
        textViewAge.setTextColor(Color.parseColor("#333333"));

        TextView textViewGender = (TextView) findViewById(R.id.GenderInfo);
        textViewGender.setText(patientGender);
        textViewGender.setTextColor(Color.parseColor("#333333"));
        
    }
}