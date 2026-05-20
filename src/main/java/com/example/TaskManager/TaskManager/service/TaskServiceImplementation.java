package com.example.TaskManager.TaskManager.service;

import com.example.TaskManager.TaskManager.model.Task;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImplementation implements TaskService{
    @Override
    public Task createTask(Task task) {
        return null;
    }

    @Override
    public List<Task> getTask(Task task) {
        return List.of();
    }

    @Override
    public Task updateTask(Task task) {
        return null;
    }

    @Override
    public Task deleteTask(Task task) {
        return null;
    }
}
