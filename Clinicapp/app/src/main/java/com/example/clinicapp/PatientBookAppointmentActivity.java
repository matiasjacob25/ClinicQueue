package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PatientBookAppointmentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_book_appointment);
        initializer();
    }
    void initializer(){
        // MAYBE A HELPER METHOD FOR THIS
        // find the patient
        Patient curPatient = (Patient) AccountManager.obtainCurrentUser();

        // add a welcome message for the logged in user
        TextView loginInfo = (TextView) findViewById(R.id.patientLoginInfo);
        loginInfo.setText("Hi, " + curPatient.getUsername());
        loginInfo.setTextColor(Color.parseColor("#333333"));

        // add the specializations to the spinner
        Spinner spinner = findViewById(R.id.spinner);

        // get doctor names
        List<String> specializationsList = Specialization.getList();

        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, specializationsList);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(arrayAdapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String tutorialsName = parent.getItemAtPosition(position).toString();
                Toast.makeText(parent.getContext(), "Selected: " + tutorialsName, Toast.LENGTH_LONG).show();
            }
            @Override
            public void onNothingSelected(AdapterView <?> parent) {
            }
        });

        // get every doctor's id alphabetically
        List<Integer> ids = DoctorDatabase.getInstance().findByFilter(null);


        // find the table layout
        TableLayout layout = (TableLayout) findViewById(R.id.doctorList);


        for (int i : ids) {
            // create a table row
            TableRow tableRow = new TableRow(PatientBookAppointmentActivity.this);
            // get the current doctor and set the name
            Doctor curDoctor = DoctorDatabase.findDoctorById(i);
            String curName = curDoctor.getUsername();
            int did = curDoctor.getId();
            // create a new TextView and set the text as the name of the current doctor
            TextView textView = new TextView(PatientBookAppointmentActivity.this);
            textView.setText(curName);
            // add styling
            textView.setPadding(10,10,10,10);
            textView.setTextColor(Color.parseColor("#333333"));
            textView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    openCheckDoctor(did);
                }
            });
            // add the TextView to the row
            tableRow.addView(textView);
            // then add the row to the layout
            layout.addView(tableRow);
        }
    }

    public void openCheckDoctor(int did){
        Intent intent = new Intent(this, CheckDoctorAvailibility.class);
        intent.putExtra("ID", did);
        startActivity(intent);
    }
}