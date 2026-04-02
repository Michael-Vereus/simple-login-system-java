package com.mika.simpleloginsystem.controller;

import android.content.Context;

import com.mika.simpleloginsystem.service.LoginService;

public class LoginController {
    private LoginService ls;
    public LoginController(Context context){
        this.ls = new LoginService(context);
    }
    public String test(){
        return ls.test();
    }
    public boolean login(String username, String password){
        boolean status = ls.authenticate(username, password);

        return  status;
    }
    public boolean signUp(String username, String password){
        return ls.crceateAcc(username, password);
    }
}
