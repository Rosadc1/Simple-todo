package com.simple.todo.api;

import org.springframework.http.HttpStatus;

public class ApiResponse {
    private String message;
    private HttpStatus status;
    private Object data;

    public ApiResponse(String message, HttpStatus status, Object data){
        this.message = message;
        this.status = status;
        this.data = data;
    }

    public ApiResponse(String message, HttpStatus status) { 
        this.message = message;
        this.status = status;
    }

    public String getMessage(){
        return this.message;
    }

    public HttpStatus getStatus(){
        return this.status;
    }

    public Object getData(){ 
        return this.data;
    }

    public void setMessage(String message){
        this.message = message;
    }

    public void setStatus(HttpStatus status){
        this.status = status;
    }

    public void setData(Object data){
        this.data = data;
    }
}
