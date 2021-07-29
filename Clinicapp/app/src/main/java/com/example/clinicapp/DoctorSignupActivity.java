package com.example.clinicapp;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;

public class DoctorSignupActivity extends AppCompatActivity implements SignUp {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_signup);
    }

    @Override
    public void openLoginActivity(View view) {
        Intent intent = new Intent(this, DoctorLoginActivity.class);
        startActivity(intent);
    }

    @Override
    public String getGender(View view) {
        //Gender gender;
        String gender = null;

        boolean checked = ((RadioButton) view).isChecked();

        switch(view.getId()) {
            case R.id.radioButtonMale:
                if(checked) {
                    gender = "Male";
                }
                break;
            case R.id.radioButtonFemale:
                if(checked) {
                    gender = "Female";
                }
                break;
            case R.id.radioButtonOther:
                if(checked) {
                    gender = "Other";
                }
                break;
        }
        return gender;
    }

    @Override
    public void addUser(View view) {

    }
}