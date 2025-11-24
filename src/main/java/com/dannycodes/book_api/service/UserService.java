package com.dannycodes.book_api.service;

import com.dannycodes.book_api.security.User;
import com.dannycodes.book_api.security.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void registerDefaultUser() {
        String email = "john@example.com"; // your default email

        if (userRepository.existsByEmail(email)) {
            return; // don't register again
        }

        User user = new User();
        user.setUsername("john_doe");
        user.setEmail(email);
       // user.setPassword("password123");
        user.setPassword(passwordEncoder.encode("password123"));
        user.setFullName("John Doe");

        userRepository.save(user);

//        {
//            "username": "john_doe",
//                "email": "john@example.com",
//                "password": "password123",
//                "fullName": "John Doe"
//        }
    }
}