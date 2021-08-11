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

        // find the doctor
        Doctor currDoctor = (Doctor) AccountManager.obtainCurrentUser();

        // welcome message
        TextView loginInfo = (TextView) findViewById(R.id.doctorName);
        loginInfo.setText(currDoctor.getUsername());
        loginInfo.setTextSize(16);

        Button scheduledAppts = (Button) findViewById(R.id.scheduledAppointments);
        scheduledAppts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Do something in response to button click
                openScheduledApptsPage(currDoctor.getId());
            }
        });

        // TO-DO: CREATE CANCELLED APPOINTMENTS AND DISPLAY PATIENTS PAGE

        Button cancelledAppts = (Button) findViewById(R.id.cancelledAppointments);
        cancelledAppts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Do something in response to button click
                openCancelledApptPage(currDoctor.getId());
            }
        });

        Button displayPatients = (Button) findViewById(R.id.myPatients);
        displayPatients.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Do something in response to button click
                openPatientDisplay(currDoctor.getId());
            }
        });
    }


    // Past and Upcoming Appts
    public void openScheduledApptsPage(int doctorID) {
        Intent intent = new Intent(this, DoctorScheduledApptPageActivity.class);
        intent.putExtra("ID", doctorID);
        startActivity(intent);
    }

    // Cancelled Appts
    public void openCancelledApptPage(int doctorID) {
        Intent intent = new Intent(this, DoctorCancelledApptPageActivity.class);
        intent.putExtra("ID", doctorID);
        startActivity(intent);
    }
    // Patients
        // This button opens a page of patients
        // Page of patients display all patients, with each patient opening up their PatientInfoActivity
    public void openPatientDisplay(int doctorID) {
        Intent intent = new Intent(this, DoctorPatientDisplayActivity.class);
        intent.putExtra("ID", doctorID);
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