package com.simple.todo.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.simple.todo.model.Goal;

public interface GoalRepository extends MongoRepository<Goal, String> {
    
    @Query("{userId: ?0}")
    List<Goal> getGoalsByUserId(String userId);

    @Query("{goalId: ?0}")
    Goal getGoalsById(String goalId);

    @Query(value = "{goalId: ?0", delete = true)
    void deleteGoalById(String goalId);

}

