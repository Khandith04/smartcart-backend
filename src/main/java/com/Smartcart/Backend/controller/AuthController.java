package com.Smartcart.Backend.controller;

import com.Smartcart.Backend.model.User;
import com.Smartcart.Backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.registerUser(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User validUser = service.loginUser(
                user.getEmail(),
                user.getPassword()
        );

        if (validUser != null) {
            return "Login Successful";
        }

        return "Invalid Credentials";
    }
}