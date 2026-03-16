package com.simple.todo.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.simple.todo.model.User;
import com.simple.todo.service.UserService;

import com.simple.todo.api.ApiResponse;
@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService;
    private static final Logger userLogger = LoggerFactory.getLogger(UserController.class); 

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/{userId}")
    public User getUserById(@PathVariable() String userId){ 
        User obtainedUser = userService.getUserById(userId);

        userLogger.info(obtainedUser.getEmail());
        return obtainedUser;
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse>deleteUserById(@PathVariable("userId") String userId){
        userService.deleteUserById(userId);
        ApiResponse response = new ApiResponse("User deleted successfully", HttpStatus.OK);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{userId}")
    public ResponseEntity updateUser(@PathVariable("userId") String userId, @RequestBody User userData){
    
    }
}
