package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

public class database_test extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_database_test);
    }
    public void saveDatabase(View view){
        PatientDatabase pd = PatientDatabase.getInstance();
        pd.save_data(this);
        DoctorDatabase dd=DoctorDatabase.getInstance();
        dd.save_data(this);
        TextView t=(TextView)(findViewById(R.id.database));
        t.setText("Save done!");
    }
    public void loadDatabase(View view){
        PatientDatabase pd = PatientDatabase.getInstance();
        pd.load_data(this);
        DoctorDatabase dd=DoctorDatabase.getInstance();
        dd.load_data(this);
        TextView t=(TextView)(findViewById(R.id.database));
        t.setText("load done!");
    }
    public void appendDatabase(View view){
        EditText username = (EditText) findViewById(R.id.username);
        String f = username.getText().toString();
        String pw="random"+f;
        Patient us=new Patient(f,pw);
        Doctor dr=new Doctor("dr."+f,pw);
        PatientDatabase.registerPatient(us);
        DoctorDatabase.registerDoctor(dr);
        TextView t=(TextView)(findViewById(R.id.database));
        t.setText("append done!");
    }
    public void showDatabase(View view){
        TextView t=(TextView)(findViewById(R.id.database));
        t.setText(PatientDatabase.getInstance().toString());
    }
}