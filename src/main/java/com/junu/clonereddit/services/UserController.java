package com.junu.clonereddit.services;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public void registerUser(@RequestBody UserRegistrationRequest request) {
        userService.registerUser(
            request.getName(),
            request.getEmail(),
            request.getPassword(),
            request.getProfession()
        );
    }
}
