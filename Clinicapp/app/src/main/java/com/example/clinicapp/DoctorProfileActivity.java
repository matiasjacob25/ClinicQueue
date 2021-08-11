package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class DoctorProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Doctor Profile");
        setContentView(R.layout.activity_doctor_profile);
    }


    // Past and Upcoming Appts
    public void openScheduledApptsPage(View view) {
        Intent intent = new Intent(this, DoctorScheduledApptPageActivity.class);
        startActivity(intent);
    }

    // Cancelled Appts
    public void openCancelledApptPage(View view) {
        Intent intent = new Intent(this, DoctorCancelledApptPageActivity.class);
        startActivity(intent);
    }

    // My Patients
    public void openPatientDisplay(View view) {
        Intent intent = new Intent(this, DoctorPatientDisplayActivity.class);
        startActivity(intent);
    }

    // Logout
    public void openSignInPageUponLogout(View view) {
        Intent intent = new Intent(this, MainActivity.class);
        AccountManager.logout();
        startActivity(intent);
    }

    // Leave clinic
    public void openSignInPageUponLeaving(View view) {
        Intent intent = new Intent(this, MainActivity.class);
        // Cancel appointments related to this doctor
        int doctorID = AccountManager.obtainCurrentUser().getId();
        DoctorDatabase.removeDoctor(doctorID);
        startActivity(intent);
    }


}