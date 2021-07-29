package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        PatientDatabase.getInstance();
        DoctorDatabase.getInstance(); //how to get
    }
    //added by Koichi
    //to be deleted later
    public void openDatabaseTest(View view){
        Intent intent = new Intent(this, database_test.class);
        startActivity(intent);
    }
    ///


}