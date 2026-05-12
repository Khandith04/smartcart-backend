package com.Smartcart.Backend.service;

import com.Smartcart.Backend.model.User;
import com.Smartcart.Backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public User registerUser(User user) {

        if(!PasswordValidator.isStrongPassword(user.getPassword())) {

            throw new RuntimeException(
                    "Password must contain uppercase, lowercase, number and special character"
            );
        }

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        return repository.save(user);
    }

    public User loginUser(String email, String password) {

        User user = repository.findByEmail(email);

        if(user != null &&
                passwordEncoder.matches(password, user.getPassword())) {

            return user;
        }

        return null;
    }
}