package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

public class DoctorInfoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_info);
        Intent intent = getIntent();
        int doctor_id = Integer.parseInt(intent.getStringExtra("ID"));
        Doctor p = DoctorDatabase.findDoctorById(doctor_id);
        //display patient information
    }
}