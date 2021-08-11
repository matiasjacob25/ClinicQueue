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
        // change the title to back to use it as a back function
        setTitle("Back");
        setContentView(R.layout.activity_logged_in_patient);

        // get the current patient from the account manager
        Patient curPatient = (Patient) AccountManager.obtainCurrentUser();

        // login info changed to logout function by Koichi
        TextView loginInfo = (TextView) findViewById(R.id.patientLoginInfo);
        loginInfo.setText("> logout");
        loginInfo.setTextSize(16);
        loginInfo.setTextColor(getResources().getColor(R.color.userHi));

        // add a welcome message for the patient
        TextView welcomeMessage=(TextView)findViewById(R.id.patientWelcomeMessage);
        welcomeMessage.setText("Hi " + curPatient.getName());

        // get the upcoming appointments
        List<PatientAppointmentService> appointments = curPatient.getUpcomingAppointments();

        // find the table layout
        TableLayout layout = (TableLayout) findViewById(R.id.appointmentList);

        // add table layout margins for each row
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

            // add TextViews to the row
            tableRow.addView(textViewDate);
            tableRow.addView(textViewDoctor);
            tableRow.setBackgroundColor(getResources().getColor(R.color.tableBackground));
            tableRow.setLayoutParams(tableRowParams);

            // then add the row to the layout
            layout.addView(tableRow);
        }

    }

    // this method opens the PatientBookAppointmentActivity for the user to filter Doctors
    public void openBookAppointment(View view) {
        Intent intent = new Intent(this, PatientBookAppointmentActivity.class);
        startActivity(intent);
    }

    // this method opens the PatientProfilePageActivity for the user to
    public void logoutFromPatient(View view) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("You have logged out from "+AccountManager.obtainCurrentUser().getUsername()).setTitle("Logout");
        builder.show();
        AccountManager.logout();
        Intent intent = new Intent(this, PatientLoginViewActivity.class);
        startActivity(intent);
    }

    // this method opens the PatientProfilePageActivity for user to see all of their appointments
    public void openPatientProfilePage(View view) {
        Intent intent = new Intent(this, PatientProfilePageActivity.class);
        startActivity(intent);
    }
}
