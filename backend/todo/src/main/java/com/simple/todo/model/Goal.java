package com.simple.todo.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "goals")
public class Goal {
    
    @Id
    private String goalId;

    private String userId;

    private String goalTitle;

    private List<String> todoIds;

    public Goal(String goalId, String userId, String goalTitle, List<String> todoIds){
        this.goalId = goalId;
        this.userId = userId;
        this.goalTitle = goalTitle;
        this.todoIds = todoIds;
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

    public List<String> getTodoIds(){
        return this.todoIds;
    }
    
}
