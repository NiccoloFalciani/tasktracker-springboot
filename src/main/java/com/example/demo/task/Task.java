package com.example.demo.task;

import jakarta.persistence.*;

import java.time.LocalDateTime;

// turns the class into a database table
@Entity
@Table(name = "tasks")

public class Task {

    // primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ID is generated automatically by the database
    private Long id;

    private String title;
    private String description;
    private boolean completed;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Task(){
    }

    public Task(String title, String description){
        this.title = title;
        this.description = description;
        this.completed = false;
    }

    public Long getId(){
        return id;
    }

    public String getTitle(){
        return title;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public String getDescription(){
        return description;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public boolean isCompleted(){
        return completed;
    }

    public void setCompleted(boolean completed){
        this.completed = completed;
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }

    public LocalDateTime getUpdatedAt(){
        return updatedAt;
    }

    // before a new record is created
    @PrePersist
    public void onCreate(){
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.completed = false;
    }

    // before a record is updated
    @PreUpdate
    public void onUpdate(){
        this.updatedAt = LocalDateTime.now();
    }
}
