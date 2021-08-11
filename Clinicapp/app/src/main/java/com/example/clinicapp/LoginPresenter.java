package com.example.clinicapp;

public class LoginPresenter {
    //Model
    private LoginModel model;
    //View
    private LoginView view;

    //constructor
    public LoginPresenter(LoginView view, LoginModel model){
        this.view=view;
        this.model=model;
    }


    public void login(boolean isDoctor){
        //validate and log in
        String usernameInput = view.getUsernameInput();
        String passwordInput = view.getPasswordInput();

        // check if a Doctor account exists
        boolean correctCredentials = false;
        if(isDoctor){
            correctCredentials=model.isDoctorFound(usernameInput, passwordInput);
        }
        else{
            correctCredentials=model.isPatientFound(usernameInput, passwordInput);
        }
        // if the entered username and password are correct log in as Doctor ow show error msg
        if (correctCredentials) {
            view.moveLoggedinPage();
        } else {
            view.displayWrong();
        }
    }
}
