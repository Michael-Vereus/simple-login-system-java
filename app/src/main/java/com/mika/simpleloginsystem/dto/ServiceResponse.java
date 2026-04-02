package com.mika.simpleloginsystem.dto;

import java.lang.reflect.Array;
import java.util.List;

public class ServiceResponse {
    private boolean status;
    private String msg;
    private List<Object> data;

    public ServiceResponse (boolean status, String msg){
        this.status = status;
        this.msg = msg;
    }
    public ServiceResponse(boolean status, String msg, List<Object> data){
        this.status = status;
        this.msg = msg;
        this.data = data;
    }
}
