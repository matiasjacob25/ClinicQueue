package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.CalendarView;
import android.widget.DatePicker;
import android.widget.TextView;

import java.util.Calendar;
import java.util.Date;

public class DoctorScheduleActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Back");
        setContentView(R.layout.activity_doctor_schedule);

        //find the logged in Doctor
        Doctor d = (Doctor)AccountManager.obtainCurrentUser();

        // add a welcome message for the logged in user
        TextView loginInfo=(TextView)findViewById(R.id.doctorLoginInfo2);
        loginInfo.setText("> logout");
        loginInfo.setTextColor(getResources().getColor(R.color.userHi));

        // other stuff to comment later
        final int didf=d.getId();

        final Calendar cldr = Calendar.getInstance();
        int day = cldr.get(Calendar.DAY_OF_MONTH);
        int month = cldr.get(Calendar.MONTH);
        int year = cldr.get(Calendar.YEAR);


        initializer(year, month, day, didf);
        CalendarView c=(CalendarView)findViewById(R.id.calendarView);
        c.setOnDateChangeListener(new CalendarView.OnDateChangeListener(){
            @Override
            public void onSelectedDayChange(CalendarView view, int year,
                                            int month, int day) {
                initializer(year,month,day,didf);
            }
        });
        c.setMinDate(System.currentTimeMillis());
        c.setMaxDate(System.currentTimeMillis()+60*60*24*7*1000);
    }
    void call(int status){
        Intent a = new Intent(DoctorScheduleActivity.this, PatientInfoActivity.class);
        a.putExtra("ID",status);
        startActivity(a);
    }
    void initializer(int year, int month, int day,final int didf){
        int[] lis= new int[]{R.id.nineSchedule, R.id.tenSchedule, R.id.elevenSchedule, R.id.twelveSchedule, R.id.oneSchedule, R.id.twoSchedule, R.id.threeSchedule, R.id.fourSchedule};
        for(int i=9;i<=16;i++){
            TextView t=(TextView)findViewById(lis[i-9]);
            if(year==-1){
                t.setText("Click to select date first");
                t.setTextColor(getResources().getColor(R.color.white));
                t.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        
                    }
                });
                continue;
            }
            int status=DoctorDatabase.findDoctorById(didf).checkStatus(new Date(year-1900,month,day,i,0));
            if(status==-1){
                t.setText("No appointments");
                t.setTextColor(getResources().getColor(R.color.white));
                t.setOnClickListener(new View.OnClickListener(){
                    @Override
                    public void onClick(View view){
                    }
                });
            }
            else{
                if(status>0) {
                    t.setText("You have an appointment with "+ PatientDatabase.findPatientById(status).getName());
                    t.setTextColor(getResources().getColor(R.color.white));
                    t.setOnClickListener(new View.OnClickListener(){
                        @Override
                        public void onClick(View view){
                            call(status);
                        }
                    });
                }
                else{
                    t.setText("Not available");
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
    public void openLogoutPage(View view) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("You have logged out from "+AccountManager.obtainCurrentUser().getUsername()).setTitle("Logout");
        builder.show();
        AccountManager.logout();
        Intent intent = new Intent(this, DoctorLoginViewActivity.class);
        startActivity(intent);
    }
}