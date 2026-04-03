package com.mika.simpleloginsystem.controller;

import android.content.Context;

import com.mika.simpleloginsystem.dto.LoginResponse;
import com.mika.simpleloginsystem.dto.ServiceResponse;
import com.mika.simpleloginsystem.service.LoginService;

public class LoginController {
    private LoginService ls;
    public LoginController(Context context){
        this.ls = new LoginService(context);
    }
    public String test(){
        return ls.test();
    }
    public LoginResponse login(String username, String password){
        // validate field if empty or not
        LoginResponse validateInput = validateInput(username, password);
        // check return type
        if(validateInput != null){ return validateInput; }

        // continue to this part if return is null
        ServiceResponse serviceResponse  = ls.authenticate(username, password);
        // return LoginResponse based on status
        if(serviceResponse.getStatus()){
            return LoginResponse.success();
        } else {
            return LoginResponse.failure(serviceResponse.getMessage());
        }
    }
    public LoginResponse signUp(String username, String password){

        LoginResponse validateInput = validateInput(username, password);
        if(validateInput != null){ return validateInput; }

        ServiceResponse serviceResponse = ls.crceateAcc(username, password);

        if(serviceResponse.getStatus()){
            return LoginResponse.successWithMessage("Sign Up Successful, go back to Login Page to login to the app");
        } else {
            return LoginResponse.failure(serviceResponse.getMessage());
        }
    }
    private LoginResponse validateInput(String username, String password){
        if (username.isEmpty() && password.isEmpty() ) {
            return LoginResponse.failure("Password and Username are Empty");
        } else if(username.isEmpty()){
            return LoginResponse.failure("Username is Empty");
        } else if (password.isEmpty()){
            return LoginResponse.failure("Password is Empty");
        } else {
            return null;
        }
    }
}
