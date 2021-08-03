package com.example.clinicapp;
import androidx.appcompat.app.AppCompatActivity;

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
        setContentView(R.layout.activity_doctor_signup);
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
        RadioGroup view=(RadioGroup)findViewById(R.id.radioGroup);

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

    @Override
    public void addUser(View view) {
        // create new Intent after signing up to go back to Log in page
        Intent intent = new Intent(this, DoctorLoginActivity.class);

        //add patient to the database
        EditText fullNameEditText = (EditText) findViewById(R.id.doctorName);
        String fullName = fullNameEditText.getText().toString();

        // add Specialization (ask Koichi)
        EditText specializationEditText = (EditText) findViewById(R.id.doctorSpecialization);
        String specialization = specializationEditText.getText().toString();
        Specialization.add_specialization(specialization);

        EditText usernameEditText = (EditText) findViewById(R.id.doctorSignupUsername);
        String username = usernameEditText.getText().toString();

        EditText passwordEditText = (EditText) findViewById(R.id.doctorSignupPassword);
        String password = passwordEditText.getText().toString();

        // have the gender
        Gender gender = new Gender(getGender(view));

        // create the new Patient
        Doctor newDoctor = new Doctor(username, password, fullName, gender,new Specialization(1));

        // check if the user can sign up
        boolean checkAndAddDoctor = ((SignupProcessor) DoctorDatabase.getInstance()).signup(newDoctor);

        if(checkAndAddDoctor){
            // return to the Patient Login page
            Button doctorSignupButton = (Button) findViewById(R.id.buttonDoctorSignup);
            startActivity(intent);
        }
        else{
            //when signup is failed bc the username is already in use

            // password rules??????

            Context context = getApplicationContext();
            CharSequence m = "A doctor with given username already exists";
            int duration = Toast.LENGTH_LONG;
            Toast toast = Toast.makeText(context, m, duration);
            toast.show();
        }
    }
}