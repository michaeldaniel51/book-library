package com.dannycodes.book_api.security;

import com.dannycodes.book_api.service.UserService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class StartupConfig {

    @Autowired
    private UserService userService;

    @PostConstruct
    public void init() {
        userService.registerDefaultUser();
        System.out.println("Default user registration completed.");
    }
}
