package com.example.taskbuddy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.taskbuddy.enums.Status;
import com.example.taskbuddy.model.Task;
import com.example.taskbuddy.repository.TaskRepository;

@Service
public class TaskService {
    
    @Autowired
    private TaskRepository taskRepository;
    
    public List<Task> findAll() {
        return taskRepository.findAll();
    }
    
    public Task findById(String id) {
        return taskRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
    }
    
    public Task save(Task task) {
        if (task.getStatus() == null) {
            task.setStatus(Status.TODO);
        }
        if (task.getTitle() != null && task.getDescription() != null &&
            taskRepository.existsByTitleAndDescription(task.getTitle(), task.getDescription())) {
            throw new com.example.taskbuddy.exception.DuplicateTaskException(
                "A task with the same title and description already exists.");
        }
        return taskRepository.save(task);
    }
    
    public Task update(String id, Task taskDetails) {
        Task existingTask = findById(id);
        
        if (taskDetails.getTitle() != null) {
            existingTask.setTitle(taskDetails.getTitle());
        }
        if (taskDetails.getDescription() != null) {
            existingTask.setDescription(taskDetails.getDescription());
        }
        if (taskDetails.getPriority() != null) {
            existingTask.setPriority(taskDetails.getPriority());
        }
        if (taskDetails.getStatus() != null) {
            existingTask.setStatus(taskDetails.getStatus());
        }
        
        return taskRepository.save(existingTask);
    }
    
    public void delete(String id) {
        taskRepository.deleteById(id);
    }
}