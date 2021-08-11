package com.example.clinicapp;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

public class DoctorLoginActivity extends AppCompatActivity implements Login{

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Back");
        setContentView(R.layout.activity_doctor_login);
    }
    @Override
    public void login(View view) {
        //validate and log in
        EditText usernameEditText = (EditText) findViewById(R.id.doctorUsername);
        String usernameInput = usernameEditText.getText().toString();

        EditText passwordEditText = (EditText) findViewById(R.id.doctorPassword);
        String passwordInput = passwordEditText.getText().toString();

        // check if a Doctor account exists
        boolean correctCredentials = AccountManager.loginAsDoctor(usernameInput, passwordInput);
        // if the entered username and password are correct log in as Doctor ow show error msg
        if (correctCredentials) {
            Intent intent = new Intent(this, LoggedInDoctorActivity.class);
            startActivity(intent);
        } else {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Wrong email or password. Please try again").setTitle("Login failed");
            builder.setPositiveButton("OK",null);
            builder.show();
        }


    }

    @Override
    public void openSignup(View view) {
        Intent intent = new Intent(this, DoctorSignupActivity.class);
        startActivity(intent);
    }
}