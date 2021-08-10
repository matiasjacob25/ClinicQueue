
package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;


import android.annotation.SuppressLint;
import android.os.Build;
import android.view.Gravity;
import android.widget.TextView;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.Toast;

import java.util.List;


public class PatientProfileActivity<upcomingAppointments> extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_profile);

        Patient curPatient = (Patient) AccountManager.obtainCurrentUser();
        String patientName = curPatient.getPatientName();

        TextView textViewName = (TextView) findViewById(R.id.PatientName);
        textViewName.setText(patientName);
        textViewName.setTextColor(Color.parseColor("#222222"));


        List<PatientAppointmentService> upcomingAppointments = curPatient.getUpcomingAppointments();

        TableLayout layout1 = (TableLayout) findViewById(R.id.upcomingAppList);

        for (PatientAppointmentService appointment : upcomingAppointments) {

            TableRow tableRow = new TableRow(PatientProfileActivity.this);
            tableRow.setGravity(Gravity.CENTER_HORIZONTAL);

            Doctor curDoctor = appointment.getDoctor();
            String curName = curDoctor.getName();

            String startTime = appointment.getStartTime().toString();

            TextView textViewDate = new TextView(PatientProfileActivity.this);
            textViewDate.setText(startTime);

            // create a new TextView and set the text as the name of the current doctor
            TextView textViewDoctor = new TextView(PatientProfileActivity.this);
            textViewDoctor.setText(curName);


            textViewDate.setPadding(10, 10, 10, 10);
            textViewDate.setTextColor(Color.parseColor("#566EF0"));
            textViewDate.setGravity(1);
            textViewDoctor.setPadding(10, 10, 10, 10);
            textViewDoctor.setTextColor(Color.parseColor("#333333"));

            tableRow.addView(textViewDate);
            tableRow.addView(textViewDoctor);

            layout1.addView(tableRow);
        }

        List<PatientAppointmentService> prevAppointments = curPatient.getPastAppointments();

        TableLayout layout2 = (TableLayout) findViewById(R.id.prevAppList);

        for (PatientAppointmentService appointment : prevAppointments) {

            TableRow tableRow = new TableRow(PatientProfileActivity.this);
            tableRow.setGravity(Gravity.CENTER_HORIZONTAL);

            Doctor curDoctor = appointment.getDoctor();
            String curName = curDoctor.getName();

            String startTime = appointment.getStartTime().toString();

            TextView textViewDate = new TextView(PatientProfileActivity.this);
            textViewDate.setText(startTime);

            // create a new TextView and set the text as the name of the current doctor
            TextView textViewDoctor = new TextView(PatientProfileActivity.this);
            textViewDoctor.setText(curName);


            textViewDate.setPadding(10, 10, 10, 10);
            textViewDate.setTextColor(Color.parseColor("#566EF0"));
            textViewDate.setGravity(1);
            textViewDoctor.setPadding(10, 10, 10, 10);
            textViewDoctor.setTextColor(Color.parseColor("#333333"));

            tableRow.addView(textViewDate);
            tableRow.addView(textViewDoctor);

            layout2.addView(tableRow);

        }
    }
}

