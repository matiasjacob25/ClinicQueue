package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import org.w3c.dom.Text;

import java.util.List;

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
    }


    // Past Appts
    public void openPrevApptPage(int doctorID) {
        Intent intent = new Intent(this, DoctorPrevApptPageActivity.class);
        intent.putExtra("ID", doctorID);
        startActivity(intent);
    }
    // Upcoming Appts
    public void openUpcomingApptPage(int doctorID) {
        Intent intent = new Intent(this, DoctorFutureApptPageActivity.class);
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