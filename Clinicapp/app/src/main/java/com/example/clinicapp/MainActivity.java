package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();
        setContentView(R.layout.activity_main);
        DataSaver.load(PatientDatabase.getInstance());
        DataSaver.load(DoctorDatabase.getInstance());
        DataSaver.load(AppointmentDatabase.getInstance());
        DataSaver.load(Specialization.getInstance());
        DataSaver.load(Gender.getInstance());
        DataSaver.load(AccountManager.getInstance());
    }
    //added by Koichi
    //to be deleted later
    public void openDatabaseTest(View view){
        Intent intent = new Intent(this, database_test.class);
        startActivity(intent);
    }
    ///
    //added by Onur
    //OpenActivity interface?
    public void openPatientLogin(View view) {
        Intent intent = new Intent(this, PatientLoginViewActivity.class);
        Button patientButton = (Button) findViewById(R.id.buttonPatient);
        startActivity(intent);
    }

    public void openDoctorLogin(View view) {
        Intent intent = new Intent(this, DoctorLoginViewActivity.class);
        Button patientButton = (Button) findViewById(R.id.buttonDoctor);
        startActivity(intent);
    }

}