package com.simple.todo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.simple.todo.model.Todo;

public interface TodoRepository extends MongoRepository<Todo, String> {
    
    @Query("{todoId: ?0}")
    Todo getTodoById(String todoId);

    @Query(value = "{todoId: ?0}", delete = true)
    Todo deleteTodoById(String todoId);   
}
