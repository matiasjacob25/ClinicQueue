package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import java.util.List;

public class DoctorPatientDisplayActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("My Patients");
        setContentView(R.layout.activity_doctor_patient_display);

        Doctor currDoctor = (Doctor) AccountManager.obtainCurrentUser();
        String doctorName = currDoctor.getName();

        List<DoctorAppointmentService> upcomingAppointments = currDoctor.getUpcomingAppointments();
        List<DoctorAppointmentService> prevAppointments = currDoctor.getPastAppointments();

        TableLayout layoutPatients = (TableLayout) findViewById(R.id.tableSix);

        // Upcoming Appointments
        for (DoctorAppointmentService appointment : upcomingAppointments) {
            TableRow tableRow = new TableRow(DoctorPatientDisplayActivity.this);

            Patient currPatient = appointment.getPatient();

            String currName = currPatient.getName();
            int pid = currPatient.getId();

            TextView textViewPatient = new TextView(DoctorPatientDisplayActivity.this);
            textViewPatient.setText("Patient " + currName);

            // add onClick function for each patient
            textViewPatient.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    openPatientInfo(pid);
                }
            });

            textViewPatient.setPadding(10,30,10,20);
            textViewPatient.setTextColor(Color.parseColor("#FF0A66B6"));

            tableRow.addView(textViewPatient);

            TableLayout.LayoutParams tableRowParams=
                    new TableLayout.LayoutParams
                            (TableLayout.LayoutParams.FILL_PARENT,TableLayout.LayoutParams.WRAP_CONTENT);
            int topMargin=10;
            int leftMargin=0;
            int rightMargin=0;
            int bottomMargin=10;
            tableRowParams.setMargins(leftMargin, topMargin, rightMargin, bottomMargin);
            tableRow.setLayoutParams(tableRowParams);

            layoutPatients.addView(tableRow);
        }

        // Prev Appointments
        for (DoctorAppointmentService appointment : prevAppointments) {
            TableRow tableRow = new TableRow(DoctorPatientDisplayActivity.this);

            Patient currPatient = appointment.getPatient();

            String currName = currPatient.getName();
            int pid = currPatient.getId();

            TextView textViewPatient = new TextView(DoctorPatientDisplayActivity.this);
            textViewPatient.setText("Patient " + currName);

            // add onClick function on the welcome message for the logged in user
            textViewPatient.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    openPatientInfo(pid);
                }
            });

            textViewPatient.setPadding(10,30,10,20);
            textViewPatient.setTextColor(Color.parseColor("#FF0A66B6"));

            tableRow.addView(textViewPatient);

            TableLayout.LayoutParams tableRowParams=
                    new TableLayout.LayoutParams
                            (TableLayout.LayoutParams.FILL_PARENT,TableLayout.LayoutParams.WRAP_CONTENT);
            int topMargin=10;
            int leftMargin=0;
            int rightMargin=0;
            int bottomMargin=10;
            tableRowParams.setMargins(leftMargin, topMargin, rightMargin, bottomMargin);
            tableRow.setLayoutParams(tableRowParams);

            layoutPatients.addView(tableRow);
        }
    }

    public void openPatientInfo(int pid) {
        Intent intent = new Intent(this, PatientInfoActivity.class);
        intent.putExtra("ID", pid);

        startActivity(intent);
    }
}