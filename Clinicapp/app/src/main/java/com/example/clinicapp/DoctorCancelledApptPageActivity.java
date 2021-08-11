package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import java.util.List;

public class DoctorCancelledApptPageActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Cancelled Appointments");
        setContentView(R.layout.activity_doctor_cancelled_appt_page);

        Doctor currDoctor = (Doctor) AccountManager.obtainCurrentUser();
        String doctorName = currDoctor.getName();

        List<DoctorAppointmentService> cancelledAppointments = currDoctor.getCancelledAppointments();

        TableLayout layoutCancelled = (TableLayout) findViewById(R.id.tableFive);

        for (DoctorAppointmentService appointment : cancelledAppointments) {
            TableRow tableRow = new TableRow(DoctorCancelledApptPageActivity.this);

            Patient currPatient = appointment.getPatient();

            String currName = currPatient.getName();
            String startTime = appointment.getStartTime().toString();

            TextView textViewDate = new TextView(DoctorCancelledApptPageActivity.this);
            textViewDate.setText(startTime);

            TextView textViewPatient = new TextView(DoctorCancelledApptPageActivity.this);
            textViewPatient.setText("Patient " + currName);

            textViewDate.setPadding(10,30,10,20);
            textViewDate.setTextColor(Color.parseColor("#566EF0"));
            textViewDate.setGravity(1);
            textViewPatient.setPadding(10,30,10,20);
            textViewPatient.setTextColor(Color.parseColor("#FF0A66B6"));

            tableRow.addView(textViewDate);
            tableRow.addView(textViewPatient);

            layoutCancelled.addView(tableRow);
        }
    }
}