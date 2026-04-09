package com.example.ApplicationTracker.controller;

import com.example.ApplicationTracker.model.User;
import com.example.ApplicationTracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
public class UserController {

    @Autowired
    private UserRepository repo;

    @PostMapping("/signup")
    public User signup(@RequestBody User user) {
        return repo.save(user);
    }

    @GetMapping("/users")
    public java.util.List<User> getUsers() {
        return repo.findAll();
    }
}