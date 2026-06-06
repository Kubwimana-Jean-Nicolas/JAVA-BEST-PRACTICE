package com.example.taskbuddy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TaskbuddyApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaskbuddyApplication.class, args);
        System.out.println("🚀 TaskBuddy Backend is running!");
        System.out.println("📋 API available at: http://localhost:8080/api/tasks");
    }
}