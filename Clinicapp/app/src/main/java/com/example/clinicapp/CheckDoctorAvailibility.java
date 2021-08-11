package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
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
        loginInfo.setText("> logout");
        loginInfo.setTextSize(16);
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
        TextView dd=(TextView) findViewById(R.id.textView3);
        dd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calendarViewer(didf, pidf);
            }
        });
        final Calendar cldr = Calendar.getInstance();
        int day = cldr.get(Calendar.DAY_OF_MONTH);
        int month = cldr.get(Calendar.MONTH);
        int year = cldr.get(Calendar.YEAR);

        initializer(year,month,day,didf, pidf);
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
    public void showBookedMessage(int year,int month, int day,int hour) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("Thank you. Your appointment has been booked at "+hour+":00 - "+(hour+1)+":00 on "+day+"/"+month+"/"+year).setTitle("Book confirmed");
        builder.setPositiveButton("OK",null);
        builder.show();
    }
    void calendarViewer(int didf, int pidf){
        final Calendar cldr = Calendar.getInstance();
        int day = cldr.get(Calendar.DAY_OF_MONTH);
        int month = cldr.get(Calendar.MONTH);
        int year = cldr.get(Calendar.YEAR);
        // date picker dialog

        DatePickerDialog picker = new DatePickerDialog(CheckDoctorAvailibility.this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int day) {
                        initializer(year,month,day,didf,pidf);
                    }
                }, year, month, day);
        picker.getDatePicker().setMinDate(System.currentTimeMillis());
        picker.getDatePicker().setMaxDate(System.currentTimeMillis()+60*60*1000*24*7);
        picker.show();
    }
    void initializer(int year, int month, int day,final int didf, final int pidf){
        TextView Datetext=(TextView) findViewById(R.id.SelectDate);
        Datetext.setText(day + "/" + (month + 1) + "/" + year);
        // ui element id's
        int[] lis= new int[]{R.id.nineSchedule, R.id.tenSchedule, R.id.elevenSchedule, R.id.twelveSchedule, R.id.oneSchedule, R.id.twoSchedule, R.id.threeSchedule, R.id.fourSchedule};
        int[] lis2= new int[]{R.id.time1, R.id.time2, R.id.time3, R.id.time4, R.id.time5, R.id.time6, R.id.time7, R.id.time8};

        for(int i=9; i<=16; i++){
            // availability slots
            TextView t = (TextView)findViewById(lis[i-9]);
            // time slots
            TextView tt = (TextView)findViewById(lis2[i-9]);

            // check if the user selected a date from calendar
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

            // check the status of the appointment
            int status=AccountManager.checkStatus(pidf,didf, year,month+1,day,i);

            // if it is available
            if(status==-1){
                t.setText("Click to book!");

                // change the background color here if it is bookable
                t.setBackgroundColor(getResources().getColor(R.color.Bookable));
                tt.setBackgroundColor(getResources().getColor(R.color.Bookable));
                // change the color of the text itself
                t.setTextColor(getResources().getColor(R.color.white));
                int finalI = i;
                t.setOnClickListener(new View.OnClickListener(){
                    @Override
                    public void onClick(View view){
                        TextView timeText=(TextView)findViewById(R.id.selectTime);
                        Date book=new Date(year-1900,month,day, finalI,0);
                        timeText.setText("You are now selecting: " + book.toString());
                        int success=AccountManager.make_appointment(pidf, didf, book);  //book
                        if(success==-1){
                            timeText.setText("book failed :( ");
                        }
                        else{
                            timeText.setText("book confirmed");
                            initializer(year, month, day, didf, pidf);
                        }
                        showBookedMessage(year,month+1,day,finalI);
                    }
                });
            } else {
                if (status == AccountManager.obtainCurrentUser().getId()) {
                    t.setText("You have booked this slot");
                    // change the background color here if the appointment is booked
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
                    // change the background color here if the appointment is not available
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
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("You have logged out from "+AccountManager.obtainCurrentUser().getUsername()).setTitle("Logout");
        builder.show();
        AccountManager.logout();
        Intent intent = new Intent(this, PatientLoginViewActivity.class);
        startActivity(intent);
    }

}