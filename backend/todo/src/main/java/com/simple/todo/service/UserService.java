package com.simple.todo.service;

import org.springframework.stereotype.Service;

import com.simple.todo.exception.userexceptions.UserNotFoundException;
import com.simple.todo.model.User;
import com.simple.todo.repository.UserRepository;

@Service
public class UserService {
    
    private final UserRepository userRepo;

    public UserService(UserRepository userRepository){
        this.userRepo = userRepository;
    }

    public User getUserById(String id){
        return this.userRepo.getUserById(id).orElseThrow(() -> new UserNotFoundException("User not found"));
    }

    public void deleteUserById(String id){
        this.userRepo.deleteUserById(id);
    }
}
