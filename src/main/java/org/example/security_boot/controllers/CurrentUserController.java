package org.example.security_boot.controllers;

import org.example.security_boot.dto.UserResponse;
import org.example.security_boot.model.User;
import org.example.security_boot.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class CurrentUserController {

    private final UserService userService;

    public CurrentUserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public UserResponse getCurrentUser(Authentication authentication) {
        User currentUser = (User) authentication.getPrincipal();
        return userService.getUser(currentUser.getId());
    }
}