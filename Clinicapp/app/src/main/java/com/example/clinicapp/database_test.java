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
        pd.save_data();
        DoctorDatabase dd=DoctorDatabase.getInstance();
        dd.save_data();
        TextView t=(TextView)(findViewById(R.id.database));
        t.setText("Save done!");
    }
    public void loadDatabase(View view){
        PatientDatabase pd = PatientDatabase.getInstance();
        pd.load_data();
        DoctorDatabase dd=DoctorDatabase.getInstance();
        dd.load_data();
        TextView t=(TextView)(findViewById(R.id.database));
        t.setText("load done!");
    }
    public void appendDatabase(View view){
        EditText username = (EditText) findViewById(R.id.username);
        EditText password = (EditText) findViewById(R.id.pwpw);
        String us = username.getText().toString();
        String pw=password.getText().toString();
        Patient pa=new Patient(us,pw, "aaa");
        Doctor dr=new Doctor(us,pw, "abc");
        boolean ok=PatientDatabase.getInstance().signup(pa)&DoctorDatabase.getInstance().signup(dr);
        TextView t=(TextView)(findViewById(R.id.database));
        if(ok) {
            t.setText("signup done!");
        }
        else{
            t.setText("signup failed :(");
        }
    }
    public void showDatabase(View view){
        TextView t=(TextView)(findViewById(R.id.database));
        t.setText(PatientDatabase.getInstance().toString());
    }
}