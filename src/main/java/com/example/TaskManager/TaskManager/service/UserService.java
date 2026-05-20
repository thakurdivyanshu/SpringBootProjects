package com.example.TaskManager.TaskManager.service;


import com.example.TaskManager.TaskManager.model.User;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface UserService {
    public List<User> getAllUsers();
    public User getUserById(Integer id);
    public ResponseEntity<String> createUser(User user);

}
