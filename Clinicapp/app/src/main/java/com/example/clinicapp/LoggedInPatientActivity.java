package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class LoggedInPatientActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_logged_in_patient);
    }

    public void openBookAppointment(View view) {
        Intent intent = new Intent(this, PatientBookAppointmentActivity.class);
        startActivity(intent);
    }
}