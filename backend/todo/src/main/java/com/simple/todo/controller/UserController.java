package com.simple.todo.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.simple.todo.model.User;
import com.simple.todo.service.UserService;

@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService;
    private static final Logger userLogger = LoggerFactory.getLogger(UserController.class); 

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable("id") String id){ 
        User obtainedUser = userService.getUserById(id);
        userLogger.info(obtainedUser.getEmail());

        return obtainedUser;
    }

    @DeleteMapping("/{id}")
    public void deleteUserById(@PathVariable("id") String id){
        userService.deleteUserById(id);
    }

    @PutMapping("/update/")
    public ResponseBody updateUser(){

    }
}
