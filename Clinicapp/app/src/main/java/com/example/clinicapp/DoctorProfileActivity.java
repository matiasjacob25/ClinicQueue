package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import java.util.List;

public class DoctorProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("My Account");
        setContentView(R.layout.activity_doctor_profile);

        // get Doctor from ID
        Doctor currDoctor = (Doctor) AccountManager.obtainCurrentUser();
        String doctorName = currDoctor.getName();

        // =============================== Upcoming Appointments ================================//
        List<DoctorAppointmentService> appointments = currDoctor.getUpcomingAppointments();

        TableLayout layoutUpcoming = (TableLayout) findViewById(R.id.tableThree);

        // add each upcoming appointment to the table
        for (DoctorAppointmentService appointment : appointments) {
            // create a table row
            TableRow tableRow = new TableRow(DoctorProfileActivity.this);
            //add styling to added row

            // get the current patient
            Patient currPatient = appointment.getPatient();

            String currName = currPatient.getName();
            int pid = currPatient.getId();
            String startTime = appointment.getStartTime().toString();

            // create a new TextView for the date of the appointment
            TextView textViewDate = new TextView(DoctorProfileActivity.this);
            textViewDate.setText(startTime);

            // create a new TextView and set the text as the name of the current patient
            TextView textViewPatient = new TextView(DoctorProfileActivity.this);
            textViewPatient.setText("Patient " + currName);

            // add onClick function on the welcome message for the logged in user
            textViewPatient.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    openPatientInfo(pid);
                }
            });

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
            TableRow tableRow = new TableRow(DoctorProfileActivity.this);
            //add styling to added row

            Patient currPatient = appointment.getPatient();

            String currName = currPatient.getName();
            int pid = currPatient.getId();
            String startTime = appointment.getStartTime().toString();

            TextView textViewDate = new TextView(DoctorProfileActivity.this);
            textViewDate.setText(startTime);

            TextView textViewPatient = new TextView(DoctorProfileActivity.this);
            textViewPatient.setText("Patient " + currName);

            // add onClick function on the welcome message for the logged in user
            textViewPatient.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    openPatientInfo(pid);
                }
            });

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

    // Patient info
    public void openPatientInfo(int pid) {
        Intent intent = new Intent(this, PatientInfoActivity.class);
        intent.putExtra("ID", pid);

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
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("Once you leave the clinic, you will no longer have access to this account.").setTitle("Warning");
        builder.setPositiveButton("Stay",null);
        builder.setPositiveButton("Leave clinic",
                new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int id) {
                Intent intent = new Intent(DoctorProfileActivity.this, MainActivity.class);
                // Cancel appointments related to this doctor
                int doctorID = AccountManager.obtainCurrentUser().getId();
                DoctorDatabase.removeDoctor(doctorID);
                startActivity(intent);
            }
        } );
         builder.show();
    }

}