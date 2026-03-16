package com.simple.todo.exception.userexceptions;

public class UserBadRequestException extends RuntimeException { 

    public UserBadRequestException(String message){
        super(message);
    }
} 