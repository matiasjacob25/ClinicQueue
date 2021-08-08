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
        String patientGender = p.getPatientGender().getString();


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

        /*
        // get the prev seen doctors list or hashmap/set
        List<PatientAppointmentService> prevAppointments = curPatient.getPastAppointments();

        // find the table layout
        TableLayout layout = (TableLayout) findViewById(R.id.prevSeenDoctorList);

        // add each upcoming appointment to the table
        for (PatientAppointmentService appointment : prevAppointments) {
            // create a table row
            TableRow tableRow = new TableRow(LoggedInPatientActivity.this);

            // get the current doctor
            Doctor curDoctor = appointment.getDoctor();
            String curName = curDoctor.getName();

            // get appointment details (date)
            String startTime = appointment.getStartTime().toString();
            //String endTime = appointment.getEndTime().toString();

            // create a new TextView for the date of the appointment
            TextView textViewDate = new TextView(PatientInfoActivity.this);
            textViewDate.setText(startTime);

            // create a new TextView and set the text as the name of the current doctor
            TextView textViewDoctor = new TextView(PatientInfoActivity.this);
            textViewDoctor.setText(curName);

            // add styling
            textViewDate.setPadding(10,10,10,10);
            textViewDate.setTextColor(Color.parseColor("#566EF0"));
            textViewDate.setGravity(1);
            textViewDoctor.setPadding(10,10,10,10);
            textViewDoctor.setTextColor(Color.parseColor("#333333"));

            //textViewDate.setOnClickListener();
            //textViewDoctor.setOnClickListener();

            // add TextViews to the row
            tableRow.addView(textViewDate);
            tableRow.addView(textViewDoctor);
            // then add the row to the layout
            layout.addView(tableRow);
        }
         */
        
    }
}