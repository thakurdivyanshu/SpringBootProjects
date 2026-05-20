package com.example.TaskManager.TaskManager.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class CreateUserRequestDTO {
    @NotBlank
    private String name;
    @NotBlank
    private String email;
    @Size(min = 6)
    private String password;

    private String priority;
    private LocalDateTime dueDate;
}
