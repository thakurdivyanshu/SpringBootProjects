package com.example.TaskManager.TaskManager.service;

import com.example.TaskManager.TaskManager.model.Task;

import java.util.List;

public interface TaskService {
    public Task createTask(Task task);
    public List<Task> getTask(Task task);
    public Task updateTask(Task task);
    public Task deleteTask(Task task);
}
