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
        // check username and password
        ServiceResponse serviceResponse = validateUsernameAndPassword(username, password);
        if(serviceResponse != null){ return serviceResponse;}

        User userFound = lr.findUserByNameAndPassword(username, password);
        if (userFound == null){ return ServiceResponse.fail("Failed to log in please check ur credentials"); }
        return ServiceResponse.success();
    }
    public ServiceResponse crceateAcc(String username, String password){

        // check username and password
        ServiceResponse serviceResponse = validateUsernameAndPassword(username, password);
        if(serviceResponse != null){ return serviceResponse;}

        User newAccount = new User(username, password);
        boolean setStatus = lr.insertNewAcc(newAccount);

        if(setStatus) { return ServiceResponse.success();}
        else { return ServiceResponse.fail("Sign Up Failed please try again later");}
    }
    private boolean invalidLength(String username){
        return username.length() < 3 || username.length() > 20;
    }
    private boolean invalidPassword(String password){
        return !hasUpperAndLower(password) || invalidLength(password) || !password.matches(".*[!@#$%&*].*");
    }
    private boolean hasUpperAndLower(String string){
        return string.matches(".*[a-z].*") && string.matches(".*[A-Z].*");
    }
    private ServiceResponse validateUsernameAndPassword(String username, String password){
        // check if username length is valid or nor
        boolean invalidUsername = invalidLength(username);
        if(invalidUsername){return ServiceResponse.fail("Username must 3 - 20 char long");}
        // check if password meets the requirement or not
        boolean invalidPassword = invalidPassword(password);
        if(invalidPassword){return ServiceResponse.fail("Password must be 3–20 characters and include uppercase, lowercase, and a special character.");}
        // if all returns false
        return null;
    }
}
