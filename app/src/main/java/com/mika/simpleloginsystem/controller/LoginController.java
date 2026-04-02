package com.mika.simpleloginsystem.controller;

import android.content.Context;

import com.mika.simpleloginsystem.dto.LoginResponse;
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
        boolean status = ls.authenticate(username, password);
        if (username.isEmpty() && password.isEmpty() ) {
            return LoginResponse.failure("Password and Username are Empty");
        } else if(username.isEmpty()){
            return LoginResponse.failure("Username is Empty");
        } else if (password.isEmpty()){
            return LoginResponse.failure("Password is Empty");
        }
        if(status){
            return LoginResponse.success();
        } else {
            return LoginResponse.failure("Unable to insert ");
        }
    }
    public String signUp(String username, String password){
        boolean status = ls.crceateAcc(username, password);
        String setMsg ;
        if(username.isEmpty() || password.isEmpty()){
            return setMsg = "Field cant be empty !";
        }
        if(status){
            setMsg = "Sign Up Successful, go back to Login Page to login to the app";
        } else {
            setMsg = "Failed to Sign Up please try again later";
        }
        return setMsg;
    }
}
