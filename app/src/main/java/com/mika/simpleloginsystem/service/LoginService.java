package com.mika.simpleloginsystem.service;

import android.content.Context;

import com.mika.simpleloginsystem.model.User;
import com.mika.simpleloginsystem.repository.LoginRepository;

public class LoginService {
    private LoginRepository lr;
    public LoginService(Context context){
        this.lr = new LoginRepository(context);
    }
    public String test(){
        return lr.test();
    }
    public boolean authenticate(String username, String password){
        User userFound = lr.findUserByNameAndPassword(username, password);
        if (userFound == null){
            return false;
        }
        return true;
    }
    public boolean crceateAcc(String username, String password){
        boolean setStatus ;
        try {
            User newAccount = new User(username, password);
            setStatus = lr.insertNewAcc(newAccount);
        } catch (Exception e){
            setStatus = false;
        }

        return setStatus;
    }
}
