package com.simple.todo.exception.UserExceptions;

import java.lang.RuntimeException;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String message){
        super(message);
    }
}
