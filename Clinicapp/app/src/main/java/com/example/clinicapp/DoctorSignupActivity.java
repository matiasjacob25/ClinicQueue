package com.example.clinicapp;
import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

public class DoctorSignupActivity extends AppCompatActivity implements SignUp {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Back");
        setContentView(R.layout.activity_doctor_signup);
        RadioGroup view = (RadioGroup) findViewById(R.id.radioGroup);
        view.check(R.id.radioButtonMale);
    }

    @Override
    public void openLoginActivity(View view) {
        Intent intent = new Intent(this, DoctorLoginActivity.class);
        startActivity(intent);
    }

    @Override
    public String getGender(View view2) {
        //Gender gender;
        String gender = null;
        RadioGroup view = (RadioGroup) findViewById(R.id.radioGroup);

        switch(view.getCheckedRadioButtonId()) {
            case R.id.radioButtonMale:
                gender = "Male";
                break;
            case R.id.radioButtonFemale:
                gender = "Female";
                break;
            case R.id.radioButtonOther:
                gender = "Other";
                break;
        }
        return gender;
    }
    void empty(String s){
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(s+" can not be empty").setTitle("Invalid input");
        builder.setPositiveButton("OK",null);
        builder.show();
    }
    @Override
    public void addUser(View view) {
        // create new Intent after signing up to go back to Log in page
        Intent intent = new Intent(this, DoctorLoginActivity.class);

        //add patient to the database
        EditText fullNameEditText = (EditText) findViewById(R.id.doctorName);
        String fullName = fullNameEditText.getText().toString();
        if(fullName.isEmpty()){
            empty("Name");
            return;
        }
        // add Specialization (ask Koichi)
        EditText specializationEditText = (EditText) findViewById(R.id.doctorSpecialization);
        String specialization = specializationEditText.getText().toString();
        if(specialization.isEmpty()){
            empty("Specialization");
            return;
        }
        EditText usernameEditText = (EditText) findViewById(R.id.doctorSignupUsername);
        String username = usernameEditText.getText().toString();
        if(username.isEmpty()){
            empty("Username");
            return;
        }
        EditText passwordEditText = (EditText) findViewById(R.id.doctorSignupPassword);
        String password = passwordEditText.getText().toString();
        if(password.isEmpty()){
            empty("Password");
            return;
        }
        // have the gender
        Gender gender = new Gender(getGender(view));

        // create the new Patient
        Doctor newDoctor = new Doctor(username, password, fullName, gender,new Specialization(specialization));

        // check if the user can sign up
        boolean checkAndAddDoctor = ((SignupProcessor) DoctorDatabase.getInstance()).signup(newDoctor);

        if(checkAndAddDoctor){
            // return to the Patient Login page
            Button doctorSignupButton = (Button) findViewById(R.id.buttonDoctorSignup);
            startActivity(intent);
        }
        else{
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("A Doctor with given username already exists").setTitle("Invalid username");
            builder.setPositiveButton("OK",null);
            builder.show();
        }
    }
}