package com.simple.todo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.simple.todo.exception.userexceptions.UserNotFoundException;
import com.simple.todo.model.User;
import com.simple.todo.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepo;

    public User getUserById(String id){
        return this.userRepo.getUserById(id).orElseThrow(() -> new UserNotFoundException("User Not Found"));
    }

    public void deleteUserById(String id){
        this.userRepo.deleteUserById(id);
    }

    public void updateUserById(String id, User newUserData){
        this.userRepo.getUserById(id).orElseThrow(() -> new UserNotFoundException("Cannot Update User: User Not Found"));  
        userRepo.save(newUserData);
    }

    public void createUser(String email){
        User newUser = new User(email);
        this.userRepo.insert(newUser);
    }
}
