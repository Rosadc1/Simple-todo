package com.simple.todo.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.simple.todo.model.User;
import com.simple.todo.service.UserService;

import com.simple.todo.api.ApiResponse;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/v1/user")
public class UserController {
    @Autowired
    private UserService userService;
    private static final Logger userLogger = LoggerFactory.getLogger(UserController.class); 


    @GetMapping("/{userId}")
    public User getUserById(@PathVariable() String userId){ 
        User obtainedUser = userService.getUserById(userId);

        userLogger.info(obtainedUser.getEmail());
        return obtainedUser;
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse> deleteUserById(@PathVariable() String userId){
        userService.deleteUserById(userId);
        ApiResponse response = new ApiResponse("User deleted successfully", HttpStatus.OK);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<ApiResponse> updateUser(@PathVariable() String userId, @RequestBody User userData){
        userService.updateUserById(userId, userData);
        ApiResponse response = new ApiResponse("User successfully updated", HttpStatus.OK);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/create")
    public ResponseEntity<String> createUser(@RequestBody String email) {   
        userService.createUser(email);
        return new ResponseEntity<>("User Sucessfuly Created", HttpStatus.CREATED);
    }
    
}
