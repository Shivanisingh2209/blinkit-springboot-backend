package com.blinkit.blinkit_backend.controller;


import com.blinkit.blinkit_backend.entity.User;
import com.blinkit.blinkit_backend.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping
    public User create(@RequestBody User user) {
        return userRepository.save(user);
    }

    @GetMapping
    public List<User> all() {
        return userRepository.findAll();
    }
}
