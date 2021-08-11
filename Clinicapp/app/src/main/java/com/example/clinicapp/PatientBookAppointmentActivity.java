package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;


import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.os.Build;
import android.view.Gravity;
import android.widget.TextView;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PatientBookAppointmentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Back");
        setContentView(R.layout.activity_patient_book_appointment);
        initializer();
    }
    GenderFilter genderFilter;
    SpecializationFilter specializationFilter;

    void initializer(){
        genderFilter=null;
        specializationFilter=null;

        // MAYBE A HELPER METHOD FOR THIS
        // find the patient
        Patient curPatient = (Patient) AccountManager.obtainCurrentUser();

        // add a welcome message for the logged in user
        TextView loginInfo = (TextView) findViewById(R.id.patientLoginInfo);
        loginInfo.setText("> logout");
        loginInfo.setTextSize(16);
        loginInfo.setTextAppearance(R.style.UserHiStyle);

        // get doctor names
        setGender();
        setSpecialization();

        // get every doctor's id alphabetically
        createTable();

    }
    private void setGender(){
        List<String> genderList = Gender.getInstance().getList();
        genderList.add(0, "Any");
        // add the specializations to the spinner
        Spinner spinner = findViewById(R.id.spinner2);
        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, genderList);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(arrayAdapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String gender = parent.getItemAtPosition(position).toString();
                if(gender=="Any"){
                    genderFilter=null;
                }
                else {
                    genderFilter = new GenderFilter(gender);
                }
                createTable();
            }
            @Override
            public void onNothingSelected(AdapterView <?> parent) {
                specializationFilter=null;
                createTable();
            }
        });
    }
    private void setSpecialization(){
        List<String> specializationsList = Specialization.getList();
        specializationsList.add(0, "Any");
        // add the specializations to the spinner
        Spinner spinner = findViewById(R.id.spinner);
        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, specializationsList);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(arrayAdapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String specName = parent.getItemAtPosition(position).toString();
                if(specName=="Any"){
                    specializationFilter=null;
                }
                else {
                    specializationFilter = new SpecializationFilter(specName);
                }
                createTable();
            }
            @Override
            public void onNothingSelected(AdapterView <?> parent) {
                specializationFilter=null;
                createTable();
            }
        });
    }

    private void createTable(){
        List<Integer> ids = DoctorDatabase.getInstance().findByFilter(new Filter[]{genderFilter,specializationFilter});
        // find the table layout
        TableLayout layout = (TableLayout) findViewById(R.id.doctorList);
        layout.removeAllViews();
        if(ids.size()==0){
            TextView t = new TextView(this);
            t.setText("No doctors found");
            layout.addView(t);
        }
        for (int i : ids) {
            // create a table row
            TableRow tableRow = new TableRow(PatientBookAppointmentActivity.this);
            // get the current doctor and set the name
            Doctor curDoctor = DoctorDatabase.findDoctorById(i);
            String curName = curDoctor.getName();
            int did = curDoctor.getId();
            // create a new TextView and set the text as the name of the current doctor
            TextView textView = new TextView(PatientBookAppointmentActivity.this);
            textView.setText("Dr. " + curName);
            //add styling to the tableRows
            TableLayout.LayoutParams tableRowParams=
                    new TableLayout.LayoutParams
                            (TableLayout.LayoutParams.FILL_PARENT,TableLayout.LayoutParams.WRAP_CONTENT);
            int topMargin=10;
            int leftMargin=0;
            int rightMargin=0;
            int bottomMargin=10;
            tableRowParams.setMargins(leftMargin, topMargin, rightMargin, bottomMargin);
            tableRow.setLayoutParams(tableRowParams);
            int DoctorElementBackgroundColor = getResources().getColor(R.color.tableBackground);
            tableRow.setBackgroundColor(DoctorElementBackgroundColor);
            tableRow.setGravity(Gravity.CENTER_HORIZONTAL);
            // add styling to TextView text
            textView.setPadding(10,30,10,20);
            textView.setTextColor(Color.parseColor("#FF0A66B6"));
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

    public void openPatientProfilePage(View view) {
        /*Intent intent = new Intent(this, PatientProfilePageActivity.class);
        startActivity(intent);*/
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("You have logged out from "+AccountManager.obtainCurrentUser().getUsername()).setTitle("Logout");
        builder.show();
        AccountManager.logout();
        Intent intent = new Intent(this, PatientLoginViewActivity.class);
        startActivity(intent);
    }
}