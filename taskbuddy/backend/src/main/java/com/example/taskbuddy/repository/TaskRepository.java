package com.example.taskbuddy.repository;

import com.example.taskbuddy.enums.Status;
import com.example.taskbuddy.model.Task;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TaskRepository extends MongoRepository<Task, String> {
    List<Task> findByStatus(Status status);
    boolean existsByTitleAndDescription(String title, String description);
}