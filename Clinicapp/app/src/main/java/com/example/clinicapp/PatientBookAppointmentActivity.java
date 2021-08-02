package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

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

        Spinner spinner = findViewById(R.id.spinner);

        // get doctor names
        ArrayList<String> arrayList = new ArrayList<>();

        // add the names to the array or set the array as the doctors name array
        arrayList.add("Cardiology");
        arrayList.add("Dermatology");
        arrayList.add("Emergency Medicine");
        arrayList.add("General Surgery");
        arrayList.add("Neurology");
        arrayList.add("Neurology2");
        arrayList.add("Neurology3");
        arrayList.add("Neurology4");

        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, arrayList);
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

        // get every doctor's id
        List<Integer> ids = DoctorDatabase.getInstance().findByFilter(null);

        // find the table layout
        TableLayout layout = (TableLayout) findViewById(R.id.doctorList);

        // maybe we want to list alphabetically??
        for (int i : ids) {
            // create a table row
            TableRow tableRow = new TableRow(PatientBookAppointmentActivity.this);
            // get the current doctor and set the name
            Doctor curDoctor = DoctorDatabase.findDoctorById(i);
            String curName = curDoctor.username;
            // create a new TextView and set the text as the name of the current doctor
            TextView textView = new TextView(PatientBookAppointmentActivity.this);
            textView.setText(curName);
            // add styling
            textView.setPadding(10,10,10,10);
            textView.setTextColor(Color.parseColor("#333333"));
            //textView.setOnClickListener();
            // add the TextView to the row
            tableRow.addView(textView);
            // then add the row to the layout
            layout.addView(tableRow);
        }
    }
}