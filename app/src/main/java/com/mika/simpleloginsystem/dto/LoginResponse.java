package com.mika.simpleloginsystem.dto;

public class LoginResponse {
    private boolean isSuccess ;
    private String msg;

    public LoginResponse(boolean isSuccess){
        this.isSuccess = isSuccess;
    }
    public LoginResponse(boolean isSuccess, String msg){
        this.isSuccess = isSuccess;
        this.msg = msg;
    }
    public boolean checkStatus (){
        return this.isSuccess;
    }
    public String getErrorMessage(){
        return this.msg;
    }
    public static LoginResponse success(){
        return new LoginResponse(true);
    }
    public static LoginResponse failure(String reason){
        return new LoginResponse(false, reason);
    }
}

