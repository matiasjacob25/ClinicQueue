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

public class LoggedInDoctorActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Back");
        setContentView(R.layout.activity_logged_in_doctor);

        //find the logged in Doctor
        Doctor curDoctor = (Doctor)AccountManager.obtainCurrentUser();

        // add a welcome message for the logged in user
        TextView loginInfo=(TextView)findViewById(R.id.doctorLoginInfo);
        loginInfo.setText("> logout");
        loginInfo.setTextColor(getResources().getColor(R.color.userHi));

        // add onClick function on the welcome message for the logged in user
        loginInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openDoctorInfo(view);
            }
        });

        // add the upcoming appointments here
        List<DoctorAppointmentService> appointments = curDoctor.getUpcomingAppointments();
        // get the appointments

        // find the table layout
        TableLayout layout = (TableLayout) findViewById(R.id.appointmentList);

        for (DoctorAppointmentService appointment : appointments) {
            // create a table row
            TableRow tableRow = new TableRow(LoggedInDoctorActivity.this);
            //add styling to added row
            tableRow.setGravity(Gravity.CENTER_HORIZONTAL);

            // get Patient's name
            Patient curPatient = appointment.getPatient();
            String curName = curPatient.getName();
            if(curName.length()>20){
                curName=curName.substring(0,20);  //!!
            }
            int pid = curPatient.getId();
            String startTime = appointment.toString();
            //String endTime = appointment.getEndTime().toString();

            // create a new TextView for the date of the appointment
            TextView textViewDate = new TextView(LoggedInDoctorActivity.this);
            textViewDate.setText(startTime);

            // create a new TextView and set the text as the name of the current doctor
            TextView textViewPatient = new TextView(LoggedInDoctorActivity.this);
            textViewPatient.setText(curName);

            // add styling
            textViewDate.setPadding(10,30,10,20);
            textViewDate.setTextColor(Color.parseColor("#566EF0"));
            textViewDate.setGravity(1);
            textViewPatient.setPadding(10,30,10,20);
            textViewPatient.setTextColor(Color.parseColor("#FF0A66B6"));

            // open the Patient's info page when clicked
            textViewPatient.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    openPatientInfoPage(pid);
                }
            });

            // add TextViews to the row
            tableRow.addView(textViewDate);
            tableRow.addView(textViewPatient);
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

            // then add the row to the layout
            layout.addView(tableRow);
        }

    }

    public void openDoctorSchedule(View view) {
        Intent intent = new Intent(this, DoctorScheduleActivity.class);
        startActivity(intent);
    }
    public void openDoctorInfo(View view) {
        Intent intent = new Intent(this, DoctorProfileActivity.class);
        startActivity(intent);
    }
    // open the Patient's info page when clicked
    public void openPatientInfoPage(int pid) {
        Intent intent = new Intent(this, PatientInfoActivity.class);
        intent.putExtra("ID", pid);
        startActivity(intent);
    }
    public void openLogoutPage(View view) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("You have logged out from "+AccountManager.obtainCurrentUser().getUsername()).setTitle("Logout");
        builder.show();
        AccountManager.logout();
        Intent intent = new Intent(this, DoctorLoginViewActivity.class);
        startActivity(intent);
    }
}