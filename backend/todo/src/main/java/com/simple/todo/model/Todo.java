package com.simple.todo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "todos")
public class Todo {
    @Id
    private String todoId;

    private String goalId;

    private String desc;
    private boolean completed;
    
    public Todo(String todoId, String desc, String goalId, boolean completed){
        super();
        this.todoId = todoId;
        this.desc = desc;
        this.completed = completed;
        this.goalId = goalId;
    }

    public String getTodoId(){
        return this.todoId;
    }

    public String getDesc(){
        return this.desc;
    }

    public String getGoalId(){
        return this.goalId;
    }

    public boolean getCompleted(){
        return this.completed;
    }

    public void setTodoId(String todoId){
        this.todoId = todoId;
    }
    
    public void setDesc(String desc){
        this.desc = desc;
    }

    public void setCompleted(boolean completed){
        this.completed = completed;
    }

    public void setGoalId(String goalId){
        this.goalId = goalId;
    }

}
