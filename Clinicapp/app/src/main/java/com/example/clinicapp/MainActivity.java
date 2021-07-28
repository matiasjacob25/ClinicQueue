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
        //edited by Koichi
        //load database from the storage
        PatientDatabase pd = PatientDatabase.getInstance();
        pd.load_data(this);
        DoctorDatabase dd=DoctorDatabase.getInstance();
        dd.load_data(this);
        //
    }
    //added by Koichi
    //to be deleted later
    public void openDatabaseTest(View view){
        Intent intent = new Intent(this, database_test.class);
        startActivity(intent);
    }
    ///


}