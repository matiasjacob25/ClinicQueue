package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import java.util.List;

public class LoggedInPatientActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Back");
        setContentView(R.layout.activity_logged_in_patient);

        // find the patient
        Patient curPatient = (Patient)AccountManager.obtainCurrentUser();

        // add a welcome message for the logged in user
        TextView loginInfo=(TextView)findViewById(R.id.patientLoginInfo);
        loginInfo.setText("> logout");
        loginInfo.setTextSize(16);
        loginInfo.setTextColor(getResources().getColor(R.color.userHi));

        /*
        //add onClick function on welcome message for current patient
        loginInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openPatientProfile(view);
            }
        });*/

        // get the upcoming appointments
        List<PatientAppointmentService> appointments = curPatient.getUpcomingAppointments();

        // find the table layout
        TableLayout layout = (TableLayout) findViewById(R.id.appointmentList);

        // add each upcoming appointment to the table
        for (PatientAppointmentService appointment : appointments) {
            // create a table row
            TableRow tableRow = new TableRow(LoggedInPatientActivity.this);
            //add styling to added row
            tableRow.setGravity(Gravity.CENTER_HORIZONTAL);

            // get the current doctor
            Doctor curDoctor = appointment.getDoctor();
            String curName = curDoctor.getName();

            // get appointment details (date)
            String startTime = appointment.toString();
            //String endTime = appointment.getEndTime().toString();

            // create a new TextView for the date of the appointment
            TextView textViewDate = new TextView(LoggedInPatientActivity.this);
            textViewDate.setText(startTime);

            // create a new TextView and set the text as the name of the current doctor
            TextView textViewDoctor = new TextView(LoggedInPatientActivity.this);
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
            // then add the row to the layout
            tableRow.setBackgroundColor(getResources().getColor(R.color.tableBackground));

            TableLayout.LayoutParams tableRowParams=
                    new TableLayout.LayoutParams
                            (TableLayout.LayoutParams.FILL_PARENT,TableLayout.LayoutParams.WRAP_CONTENT);
            int topMargin=10;
            int leftMargin=0;
            int rightMargin=0;
            int bottomMargin=10;
            tableRowParams.setMargins(leftMargin, topMargin, rightMargin, bottomMargin);
            tableRow.setLayoutParams(tableRowParams);

            layout.addView(tableRow);
        }

    }

    public void openBookAppointment(View view) {
        Intent intent = new Intent(this, PatientBookAppointmentActivity.class);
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
    public void openPatientProfilePage2(View view) {
        Intent intent = new Intent(this, PatientProfilePageActivity.class);
        startActivity(intent);
    }
}
