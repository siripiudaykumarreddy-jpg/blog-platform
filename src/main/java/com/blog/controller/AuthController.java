package com.blog.controller;

import com.blog.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User loggedIn = userService.login(user.getEmail(), user.getPassword());

        if (loggedIn != null) {
            return "Login Successful";
        }

        return "Invalid Email or Password";
    }
}