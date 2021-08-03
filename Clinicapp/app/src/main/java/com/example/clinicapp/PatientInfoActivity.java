package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

public class PatientInfoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_info);
        Intent intent = getIntent();
        int patient_id = Integer.parseInt(intent.getStringExtra("ID"));
        Patient p = PatientDatabase.findPatientById(patient_id);
        //display patient information
        
    }
}