package com.simple.todo.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class User {
    @Id
    private String userId;
    
    private String email;

    private List<Goal> goals;


    public User(String userId, String email, List<Goal> goals){
        this.userId = userId;
        this.goals = goals;
        this.email = email;
    }

    public String getUserId(){
        return this.userId;
    }

    public String getEmail(){
        return this.email;
    }

    public List<Goal> getGoals(){
        return this.goals;
    }

    public void setUserId(String id){
        this.userId = id;
    }

    public void setGoals(List<Goal> goals){
        this.goals = goals;
    }
}
