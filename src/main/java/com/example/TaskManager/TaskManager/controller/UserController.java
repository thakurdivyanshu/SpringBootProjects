package com.example.TaskManager.TaskManager.controller;


import com.example.TaskManager.TaskManager.model.User;
import com.example.TaskManager.TaskManager.service.TaskService;
import com.example.TaskManager.TaskManager.service.UserService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    private final UserService userService;
    private final TaskService taskService;

    public UserController(UserService userService, TaskService taskService){
        this.userService=userService;
        this.taskService=taskService;
    }

    //create user
    @PutMapping("/user/create")
    public ResponseEntity<String> createUser(@RequestBody User user){
       return  userService.createUser(user);

    }

    //fetch all users
    @GetMapping("/user/getAllUsers")
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    //fetch by id
    @GetMapping("/user/getUserById/{id}")
    public User getUserById(@PathVariable Integer id){
        return userService.getUserById(id);
    }



}
