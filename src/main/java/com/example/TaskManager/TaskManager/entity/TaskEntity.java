package com.example.TaskManager.TaskManager.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
@Entity
public class TaskEntity {
    @NotBlank
    @Column(nullable = false)
    private String title;
    
    @NotBlank
    private String desc;
    private String status;
    private String priority;
    
    
    private LocalDateTime dueDate;
    @CreationTimestamp
    private LocalDateTime createdAt;
}
