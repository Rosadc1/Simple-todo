package com.simple.todo.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class User {
    @Id
    private String userId;
    
    private String email;

    private List<String> goalIds;


    public User(String userId, String email, List<String> goalIds){
        this.userId = userId;
        this.goalIds = goalIds;
        this.email = email;
    }

    public String getUserId(){
        return this.userId;
    }

    public String getEmail(){
        return this.email;
    }

    public List<String> getGoals(){
        return this.goalIds;
    }

    public void setUserId(String id){
        this.userId = id;
    }

    public void setGoals(List<String> goals){
        this.goalIds = goals;
    }
}
