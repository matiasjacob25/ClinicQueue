package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Calendar;
import java.util.Date;

public class CheckDoctorAvailibility extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Back");
        setContentView(R.layout.activity_check_doctor_availibility);

        // find the patient
        Patient curPatient = (Patient) AccountManager.obtainCurrentUser();

        // add a welcome message for the logged in user
        TextView loginInfo = (TextView) findViewById(R.id.patientLoginInfo);
        loginInfo.setText("Hi, " + curPatient.getUsername());
        loginInfo.setTextColor(getResources().getColor(R.color.userHi));

        // get the Doctor's id from the previous Activity
        Intent intent = getIntent();
        Bundle bundle = intent.getExtras();

        int did = -1;
        if (bundle != null) {
            did = (int) bundle.get("ID");
        }
        final int didf = did;

        // find the Doctor from the id
        Doctor curDoctor = (Doctor) DoctorDatabase.findDoctorById(did);
        String doctorName = curDoctor.getName();

        // add the doctor's name to the ui
        TextView doctorInfo = (TextView) findViewById(R.id.checkDoctorName);
        doctorInfo.setText("Dr."+ doctorName + "'s " + "Availability");
        doctorInfo.setTextColor(getResources().getColor(R.color.ActionBarTitleBackground));
        doctorInfo.setTextSize(16);
        final int pidf=curPatient.getId();
        TextView Datetext=(TextView) findViewById(R.id.SelectDate);
        Datetext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calendarViewer(didf, pidf);
            }
        });

        initializer(-1,-1,-1,didf, pidf);
        /*
        // tell the Patient that they booked the appointment and add the appointment to both
        Button button = (Button) findViewById(R.id.buttonBookAppointment);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showBookedMessage();
            }
        });*/
    }

    /*public void showBookedMessage() {
        Context context = getApplicationContext();
        CharSequence m = "Thank you. Your appointment has been booked";
        int duration = Toast.LENGTH_LONG;
        Toast toast = Toast.makeText(context, m, duration);
        toast.show();
    }*/
    void calendarViewer(int didf, int pidf){
        final Calendar cldr = Calendar.getInstance();
        int day = cldr.get(Calendar.DAY_OF_MONTH);
        int month = cldr.get(Calendar.MONTH);
        int year = cldr.get(Calendar.YEAR);
        // date picker dialog
        TextView Datetext=(TextView) findViewById(R.id.SelectDate);
        DatePickerDialog picker = new DatePickerDialog(CheckDoctorAvailibility.this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int day) {
                        Datetext.setText(day + "/" + (month + 1) + "/" + year);
                        initializer(year,month,day,didf,pidf);
                    }
                }, year, month, day);
        picker.show();
    }
    void initializer(int year, int month, int day,final int didf, final int pidf){
        int[] lis= new int[]{R.id.nineSchedule, R.id.tenSchedule, R.id.elevenSchedule, R.id.twelveSchedule, R.id.oneSchedule, R.id.twoSchedule, R.id.threeSchedule, R.id.fourSchedule};
        int[] lis2= new int[]{R.id.time1, R.id.time2, R.id.time3, R.id.time4, R.id.time5, R.id.time6, R.id.time7, R.id.time8};

        for(int i=9;i<=16;i++){
            TextView t=(TextView)findViewById(lis[i-9]);
            TextView tt=(TextView)findViewById(lis2[i-9]);
            if(year==-1){
                t.setText("Click to select date first");
                t.setTextColor(getResources().getColor(R.color.white));
                tt.setTextColor(getResources().getColor(R.color.white));
                t.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        calendarViewer(didf, pidf);
                    }
                });
                continue;
            }
            int status=AccountManager.checkStatus(pidf,didf, year,month+1,day,i);
            if(status==-1){
                t.setText("Click to book!");
                t.setBackgroundColor(getResources().getColor(R.color.Bookable));
                tt.setBackgroundColor(getResources().getColor(R.color.Bookable));
                t.setTextColor(getResources().getColor(R.color.white));
                int finalI = i;
                t.setOnClickListener(new View.OnClickListener(){
                    @Override
                    public void onClick(View view){
                        TextView t=(TextView)findViewById(R.id.selectTime);
                        Date book=new Date(year-1900,month,day, finalI,0);
                        t.setText("You are now selecting: "+book.toString());
                        int success=AccountManager.make_appointment(pidf, didf, book);  //book
                        if(success==-1){
                            t.setText("book failed :( ");
                            t.setTextColor(getResources().getColor(R.color.white));
                        }
                        else{
                            t.setText("book succeeded ! book id: "+success);
                            t.setTextColor(getResources().getColor(R.color.white));
                            initializer(year, month, day, didf, pidf);
                        }
                    }
                });
            } else {
                if (status == AccountManager.obtainCurrentUser().getId()) {
                    t.setText("You have booked this slot");
                    t.setBackgroundColor(getResources().getColor(R.color.Booked));
                    tt.setBackgroundColor(getResources().getColor(R.color.Booked));
                    t.setTextColor(getResources().getColor(R.color.white));
                    t.setOnClickListener(new View.OnClickListener(){
                        @Override
                        public void onClick(View view){
                            //add some code in future
                        }
                    });
                } else {
                    t.setText("Not available");
                    t.setBackgroundColor(getResources().getColor(R.color.NotAvailable));
                    tt.setBackgroundColor(getResources().getColor(R.color.NotAvailable));
                    t.setTextColor(getResources().getColor(R.color.white));
                    t.setOnClickListener(new View.OnClickListener(){
                        @Override
                        public void onClick(View view){
                        }
                    });
                }
            }
        }
    }

    public void openPatientProfilePage(View view) {
        Intent intent = new Intent(this, PatientProfilePageActivity.class);
        startActivity(intent);
    }

}