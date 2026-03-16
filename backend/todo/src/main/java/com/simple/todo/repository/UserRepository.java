package com.simple.todo.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.simple.todo.model.User;

public interface UserRepository extends MongoRepository<User, String>{
    
    @Query(value = "{userId: ?0}")
    Optional<User> getUserById(String userId);   

    @Query(value = "{userId: ?0", delete = true)
    void deleteUserById(String userId);

}
