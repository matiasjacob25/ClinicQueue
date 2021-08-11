package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import java.util.List;

public class PatientProfilePageActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_patient_profile_page);

        // find the patient
        Patient curPatient = (Patient)AccountManager.obtainCurrentUser();

        // add a welcome message for the logged in user
        TextView loginInfo2=(TextView)findViewById(R.id.patientLoginInfo2);
        loginInfo2.setText("> logout");
        loginInfo2.setTextSize(16);
        loginInfo2.setTextColor(getResources().getColor(R.color.userHi));

        TextView loginInfo=(TextView) findViewById(R.id.patientNameProfile);
        loginInfo.setText(curPatient.getName()+"'s appointments");
        loginInfo.setTextSize(16);
        setTitle("Back");

        // get the upcoming appointments
        List<PatientAppointmentService> appointments = curPatient.getUpcomingAppointments();

        // find the table layout
        TableLayout layout = (TableLayout) findViewById(R.id.tableOne);

        // table layout
        TableLayout.LayoutParams tableRowParams=
                new TableLayout.LayoutParams
                        (TableLayout.LayoutParams.FILL_PARENT,TableLayout.LayoutParams.WRAP_CONTENT);
        int topMargin=10;
        int leftMargin=0;
        int rightMargin=0;
        int bottomMargin=10;
        tableRowParams.setMargins(leftMargin, topMargin, rightMargin, bottomMargin);


        // add each upcoming appointment to the table
        for (PatientAppointmentService appointment : appointments) {
            // create a table row
            TableRow tableRow = new TableRow(PatientProfilePageActivity.this);
            //add styling to added row


            // get the current doctor
            Doctor curDoctor = appointment.getDoctor();
            String curName = curDoctor.getName();

            // get appointment details (date)
            String startTime = appointment.toString();
            //String endTime = appointment.getEndTime().toString();

            // create a new TextView for the date of the appointment
            TextView textViewDate = new TextView(PatientProfilePageActivity.this);
            textViewDate.setText(startTime);

            // create a new TextView and set the text as the name of the current doctor
            TextView textViewDoctor = new TextView(PatientProfilePageActivity.this);
            textViewDoctor.setText("Dr. " + curName);

            // add styling
            textViewDate.setPadding(10,30,10,20);
            textViewDate.setTextColor(Color.parseColor("#566EF0"));
            textViewDate.setGravity(1);
            textViewDoctor.setPadding(10,30,10,20);
            textViewDoctor.setTextColor(Color.parseColor("#FF0A66B6"));

            //textViewDate.setOnClickListener();
            //textViewDoctor.setOnClickListener();

            // add TextViews to the row
            tableRow.addView(textViewDate);
            tableRow.addView(textViewDoctor);
            tableRow.setLayoutParams(tableRowParams);
            tableRow.setBackgroundColor(getResources().getColor(R.color.tableBackground));            // then add the row to the layout
            layout.addView(tableRow);
        }

        // then add the prev seen doctor list
        // get the upcoming appointments
        List<PatientAppointmentService> prevAppointments = curPatient.getPastAppointments();

        // find the table layout
        TableLayout layoutPrev = (TableLayout) findViewById(R.id.tableTwo);

        // add each upcoming appointment to the table
        for (PatientAppointmentService appointment : prevAppointments) {
            // create a table row
            TableRow tableRow = new TableRow(PatientProfilePageActivity.this);
            //add styling to added row


            // get the current doctor
            Doctor curDoctor = appointment.getDoctor();
            String curName = curDoctor.getName();

            // get appointment details (date)
            String startTime = appointment.toString();
            //String endTime = appointment.getEndTime().toString();

            // create a new TextView for the date of the appointment
            TextView textViewDate = new TextView(PatientProfilePageActivity.this);
            textViewDate.setText(startTime);

            // create a new TextView and set the text as the name of the current doctor
            TextView textViewDoctor = new TextView(PatientProfilePageActivity.this);
            textViewDoctor.setText("Dr. " + curName);

            // add styling
            textViewDate.setPadding(10,30,10,20);
            textViewDate.setTextColor(Color.parseColor("#566EF0"));
            textViewDate.setGravity(1);
            textViewDoctor.setPadding(10,30,10,20);
            textViewDoctor.setTextColor(Color.parseColor("#FF0A66B6"));

            //textViewDate.setOnClickListener();
            //textViewDoctor.setOnClickListener();

            // add TextViews to the row
            tableRow.addView(textViewDate);
            tableRow.addView(textViewDoctor);
            tableRow.setBackgroundColor(getResources().getColor(R.color.tableBackground));            // then add the row to the layout
            tableRow.setLayoutParams(tableRowParams);
            // then add the row to the layout
            layoutPrev.addView(tableRow);
        }
    }

    public void patientLogout(View view) {
        AccountManager.logout();
        Intent intent = new Intent(this, PatientLoginViewActivity.class);
        startActivity(intent);
    }
    public void openPatientProfilePage(View view) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("You have logged out from "+AccountManager.obtainCurrentUser().getUsername()).setTitle("Logout");
        builder.show();
        AccountManager.logout();
        Intent intent = new Intent(this, PatientLoginViewActivity.class);
        startActivity(intent);
    }
}