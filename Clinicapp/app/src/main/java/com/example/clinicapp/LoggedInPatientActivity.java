package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

public class LoggedInPatientActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_logged_in_patient);

        // find the patient
        Patient curPatient = (Patient)AccountManager.obtainCurrentUser();
        TextView loginInfo=(TextView)findViewById(R.id.patientLoginInfo);
        loginInfo.setText("You are now logged in as: "+curPatient.username);

        // add the upcoming appointments here

        // get the appointments



        /// we're gonna use PatientAppointmentService probably here
        // Set<Appointment> appointments = PatientDatabase.getInstance().getAppointments();

        // find the table layout
        TableLayout layout = (TableLayout) findViewById(R.id.appointmentList);





        /*
        for (Appointment appointment : appointments) {
            // create a table row
            TableRow tableRow = new TableRow(LoggedInPatientActivity.this);

            // get the current doctor
            Doctor curDoctor = appointment.doctor
            String curName = curDoctor.name;

            // get appointment details (date)
            // ...

            // create a new TextView for the date of the appointment
            TextView textViewDate = new TextView(LoggedInPatientActivity.this);
            textViewDate.setTextDoctor(curName);

            // create a new TextView and set the text as the name of the current doctor
            TextView textViewDoctor = new TextView(LoggedInPatientActivity.this);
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

    public void openBookAppointment(View view) {
        Intent intent = new Intent(this, PatientBookAppointmentActivity.class);
        startActivity(intent);
    }
}