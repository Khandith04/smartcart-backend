package com.Smartcart.Backend.controller;

import com.Smartcart.Backend.model.User;
import com.Smartcart.Backend.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins="http://localhost:3000")

public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public User register(
            @RequestBody User user){

        System.out.println(
                "REGISTER WORKING : " +
                        user.getUsername()
        );

        return service.registerUser(
                user
        );

    }

    @PostMapping("/login")
    public User login(
            @RequestBody User user){

        System.out.println(
                "LOGIN WORKING : " +
                        user.getEmail()
        );

        return service.loginUser(
                user.getEmail(),
                user.getPassword()
        );

    }

}