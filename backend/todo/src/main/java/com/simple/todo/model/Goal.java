package com.simple.todo.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class Goal {
    
    @Id
    private String goalId;

    private String userId;

    private String goalTitle;

    private List<Todo> todos;

    public Goal(String goalId, String userId, String goalTitle, List<Todo> todos){
        this.goalId = goalId;
        this.userId = userId;
        this.goalTitle = goalTitle;
        this.todos = todos;
    }

    public String getGoalId(){
        return this.goalId;
    }

    public String getGoalTitle(){
        return this.goalTitle;
    }
    
    public String getUserId(){
        return this.userId;    
    }

    public List<Todo> getTodos(){
        return this.todos;
    }
    
}
