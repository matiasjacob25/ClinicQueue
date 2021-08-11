package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import java.util.List;

public class DoctorScheduledApptPageActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Scheduled Appointments");
        setContentView(R.layout.activity_doctor_scheduled_appt_page);

        Intent intent = getIntent();
        Bundle bundle = intent.getExtras();

        int doctorID = -1;
        if (bundle != null) {
            doctorID = (int)bundle.get("ID");
        }
        final int fDoctorID = doctorID;

        // get Doctor from ID
        Doctor currDoctor = (Doctor) DoctorDatabase.findDoctorById(doctorID);
        String doctorName = currDoctor.getName();

        // =============================== Upcoming Appointments ================================//
        List<DoctorAppointmentService> appointments = currDoctor.getUpcomingAppointments();

        TableLayout layoutUpcoming = (TableLayout) findViewById(R.id.tableThree);

        // add each upcoming appointment to the table
        for (DoctorAppointmentService appointment : appointments) {
            // create a table row
            TableRow tableRow = new TableRow(DoctorScheduledApptPageActivity.this);
            //add styling to added row

            // get the current patient
            Patient currPatient = appointment.getPatient();

            String currName = currPatient.getName();
            String startTime = appointment.getStartTime().toString();

            // create a new TextView for the date of the appointment
            TextView textViewDate = new TextView(DoctorScheduledApptPageActivity.this);
            textViewDate.setText(startTime);

            // create a new TextView and set the text as the name of the current patient
            TextView textViewPatient = new TextView(DoctorScheduledApptPageActivity.this);
            textViewPatient.setText("Patient " + currName);

            // add styling
            textViewDate.setPadding(10,30,10,20);
            textViewDate.setTextColor(Color.parseColor("#566EF0"));
            textViewDate.setGravity(1);
            textViewPatient.setPadding(10,30,10,20);
            textViewPatient.setTextColor(Color.parseColor("#FF0A66B6"));

            //textViewDate.setOnClickListener();
            //textViewDoctor.setOnClickListener();

            // add TextViews to the row
            tableRow.addView(textViewDate);
            tableRow.addView(textViewPatient);
            // then add the row to the layout
            layoutUpcoming.addView(tableRow);
        }

        // =============================== Past Appointments ================================//
        List<DoctorAppointmentService> prevAppointments = currDoctor.getPastAppointments();

        // find the table layout
        TableLayout layoutPrev = (TableLayout) findViewById(R.id.tableFour);

        // add each upcoming appointment to the table
        for (DoctorAppointmentService appointment : prevAppointments) {
            // create a table row
            TableRow tableRow = new TableRow(DoctorScheduledApptPageActivity.this);
            //add styling to added row

            Patient currPatient = appointment.getPatient();

            String currName = currPatient.getName();
            String startTime = appointment.getStartTime().toString();

            TextView textViewDate = new TextView(DoctorScheduledApptPageActivity.this);
            textViewDate.setText(startTime);

            TextView textViewPatient = new TextView(DoctorScheduledApptPageActivity.this);
            textViewPatient.setText("Patient " + currName);

            // add styling
            textViewDate.setPadding(10,30,10,20);
            textViewDate.setTextColor(Color.parseColor("#566EF0"));
            textViewDate.setGravity(1);
            textViewPatient.setPadding(10,30,10,20);
            textViewPatient.setTextColor(Color.parseColor("#FF0A66B6"));

            //textViewDate.setOnClickListener();
            //textViewDoctor.setOnClickListener();

            // add TextViews to the row
            tableRow.addView(textViewDate);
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

            // then add the row to the layout
            layoutPrev.addView(tableRow);
        }
    }



}