package com.Smartcart.Backend.service;
import java.util.List;
import com.Smartcart.Backend.model.User;
import com.Smartcart.Backend.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder encoder;

    public User registerUser(User user){

        user.setPassword(
                encoder.encode(
                        user.getPassword()
                )
        );

        return repo.save(user);

    }

    public User loginUser(
            String email,
            String password){

        User user =
                repo.findByEmail(email)
                        .orElse(null);

        if(user == null){

            return null;

        }

        if(encoder.matches(
                password,
                user.getPassword())){

            return user;

        }


        return null;

    }

}