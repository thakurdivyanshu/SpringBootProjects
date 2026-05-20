package com.example.TaskManager.TaskManager.service;

import com.example.TaskManager.TaskManager.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImplementation implements UserService {


    @Override
    public ResponseEntity<String> createUser(User user) {
        return null;
    }

    @Override
    public List<User> getAllUsers(){
        return null;
    }

    @Override
    public User getUserById(Integer id) {
        return null;
    }
}
