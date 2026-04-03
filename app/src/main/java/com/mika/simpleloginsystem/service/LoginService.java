package com.mika.simpleloginsystem.service;

import android.content.Context;

import com.mika.simpleloginsystem.dto.ServiceResponse;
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
    public ServiceResponse authenticate(String username, String password){
        //  needed to add a checking before passing it into db such as checking if
        //  the password is more than 3 chars and contain special char and
        // a checking for username if the username is more than 3 chars
        User userFound = lr.findUserByNameAndPassword(username, password);
        if (userFound == null){
            return ServiceResponse.fail("Failed to log in please check ur credentials");
        }
        return ServiceResponse.success();
    }
    public ServiceResponse crceateAcc(String username, String password){
        boolean setStatus = false;

        User newAccount = new User(username, password);
        setStatus = lr.insertNewAcc(newAccount);

        if(setStatus) {
            return ServiceResponse.success();
        } else {
            return ServiceResponse.fail("Sign Up Failed please try again later");
        }
    }
}
