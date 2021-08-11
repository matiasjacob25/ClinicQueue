package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import java.util.List;

public class DoctorCancelledApptActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Cancelled Appointments");
        setContentView(R.layout.activity_doctor_cancelled_appt);

        // get Doctor from ID
        Doctor currDoctor = (Doctor) AccountManager.obtainCurrentUser();
        String doctorName = currDoctor.getName();

        List<DoctorAppointmentService> cancelledAppointments = currDoctor.getUpcomingAppointments();

        TableLayout layoutUpcoming = (TableLayout) findViewById(R.id.tableFive);

        // add each upcoming appointment to the table
        for (DoctorAppointmentService appointment : cancelledAppointments) {
            // create a table row
            TableRow tableRow = new TableRow(DoctorCancelledApptActivity.this);
            //add styling to added row

            // get the current patient
            Patient currPatient = appointment.getPatient();

            String currName = currPatient.getName();
            String startTime = appointment.getStartTime().toString();

            // create a new TextView for the date of the appointment
            TextView textViewDate = new TextView(DoctorCancelledApptActivity.this);
            textViewDate.setText(startTime);

            // create a new TextView and set the text as the name of the current patient
            TextView textViewPatient = new TextView(DoctorCancelledApptActivity.this);
            textViewPatient.setText("Patient " + currName);

            // add styling
            textViewDate.setPadding(10, 30, 10, 20);
            textViewDate.setTextColor(Color.parseColor("#566EF0"));
            textViewDate.setGravity(1);
            textViewPatient.setPadding(10, 30, 10, 20);
            textViewPatient.setTextColor(Color.parseColor("#FF0A66B6"));

            //textViewDate.setOnClickListener();
            //textViewDoctor.setOnClickListener();

            // add TextViews to the row
            tableRow.addView(textViewDate);
            tableRow.addView(textViewPatient);
            // then add the row to the layout
            layoutUpcoming.addView(tableRow);
        }
    }
}