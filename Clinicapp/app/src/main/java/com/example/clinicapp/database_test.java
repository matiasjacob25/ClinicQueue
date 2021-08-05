package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import java.util.Date;

public class database_test extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_database_test);
    }
    public void saveDatabase(View view){
        PatientDatabase pd = PatientDatabase.getInstance();
        DataSaver.save(pd);
        DoctorDatabase dd=DoctorDatabase.getInstance();
        DataSaver.save(dd);
        TextView t=(TextView)(findViewById(R.id.database));
        t.setText("Save done!");
    }
    public void loadDatabase(View view){
        PatientDatabase pd = PatientDatabase.getInstance();
        DataSaver.load(pd);
        DoctorDatabase dd=DoctorDatabase.getInstance();
        DataSaver.load(dd);
        TextView t=(TextView)(findViewById(R.id.database));
        t.setText("load done!");
    }
    public void appendDatabase(View view){
        EditText username = (EditText) findViewById(R.id.username);
        EditText password = (EditText) findViewById(R.id.pwpw);
        String us = username.getText().toString();
        String pw=password.getText().toString();
        Patient pa=new Patient(us,pw, "aaa", 14, new Date(2021,8,17),new Gender("Male"));
        Doctor dr=new Doctor(us,pw, "abc",new Gender("Male"),new Specialization(1));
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
        t.setText(PatientDatabase.getInstance().toString()+"\n doctor \n"+DoctorDatabase.getInstance().toString());
    }
    public void addSpecialization(View view){
        EditText t=(EditText)findViewById(R.id.textspec);
        String sp = t.getText().toString();
        Specialization.add_specialization(sp);
        TextView tt=(TextView)(findViewById(R.id.database));
        tt.setText("Specialization Done!");
    }
    public void addAppointment(View view){
        EditText pid=(EditText)findViewById(R.id.Pid);
        EditText did=(EditText)findViewById(R.id.Did);
        EditText hour=(EditText)findViewById(R.id.Hour);
        /*
        A year y is represented by the integer y - 1900.
A month is represented by an integer from 0 to 11; 0 is January, 1 is February, and so forth; thus 11 is December.
         */
        Date d = new Date(2021-1900,8-1,3,14,Integer.parseInt(hour.getText().toString()));
        //Date d1 = new Date(2022-1900,8-1,3,13,Integer.parseInt(hour.getText().toString()));
        AccountManager.make_appointment(Integer.parseInt(pid.getText().toString()),Integer.parseInt(did.getText().toString()), d);
        //AccountManager.make_appointment(Integer.parseInt(pid.getText().toString()),Integer.parseInt(did.getText().toString()), d1);
        TextView tt=(TextView)(findViewById(R.id.database));
        tt.setText("Appointment Done!"+d.toString());
    }

}