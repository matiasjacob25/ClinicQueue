package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import java.util.Date;
import java.util.List;

public class PatientInfoActivity extends AppCompatActivity {

    private String getB(Date a){
        int year=a.getYear()+1900;
        int month=a.getMonth()+1;
        int day=a.getDate();
        return day+"/"+month+"/"+year;
    }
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
        setTitle(patientName+"'s Profile");
        String patientBday =  getB(p.getPatientBday());
        int patientAge = p.getPatientAge();
        String patientGender = p.getPatientGender().getString();

        // Patient info
        TextView textViewName = (TextView) findViewById(R.id.a);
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


        // get the prev seen doctors list or hashmap/set
        List<PatientAppointmentService> prevAppointments = p.getPastAppointments();

        // find the table layout
        TableLayout layout = (TableLayout) findViewById(R.id.prevSeenDoctorList);

        layout.removeAllViews();

        if(prevAppointments.size()==0){
            TextView textView1 = new TextView(PatientInfoActivity.this);
            textView1.setText("There is nothing to show");
            layout.addView(textView1);
        }

        // add each upcoming appointment to the table
        for (PatientAppointmentService appointment : prevAppointments) {
            // create a table row
            TableRow tableRow = new TableRow(PatientInfoActivity.this);

            // get the current doctor
            Doctor curDoctor = appointment.getDoctor();
            String curName = curDoctor.getName();

            // get appointment details (date)
            String startTime = appointment.toString();

            // create a new TextView for the date of the appointment
            TextView textViewStartDate = new TextView(PatientInfoActivity.this);
            textViewStartDate.setText(startTime);

            // create a new TextView and set the text as the name of the current doctor
            TextView textViewDoctorName = new TextView(PatientInfoActivity.this);
            textViewDoctorName.setText(curName);

            // add styling
            textViewStartDate.setPadding(10, 10, 10, 10);
            textViewStartDate.setTextColor(Color.parseColor("#566EF0"));
            textViewStartDate.setGravity(1);
            textViewDoctorName.setPadding(10, 10, 10, 10);
            textViewDoctorName.setTextColor(Color.parseColor("#333333"));

            //textViewDate.setOnClickListener();
            //textViewDoctor.setOnClickListener();

            // add TextViews to the row
            tableRow.addView(textViewStartDate);
            tableRow.addView(textViewDoctorName);

            TableLayout.LayoutParams tableRowParams=
                    new TableLayout.LayoutParams
                            (TableLayout.LayoutParams.FILL_PARENT,TableLayout.LayoutParams.WRAP_CONTENT);
            int topMargin=10;
            int leftMargin=0;
            int rightMargin=0;
            int bottomMargin=10;
            tableRowParams.setMargins(leftMargin, topMargin, rightMargin, bottomMargin);
            tableRow.setLayoutParams(tableRowParams);
            tableRow.setBackgroundColor(getResources().getColor(R.color.tableBackground));

            // then add the row to the layout
            layout.addView(tableRow);
        }
    }

}