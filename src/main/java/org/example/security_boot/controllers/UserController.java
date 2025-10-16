package org.example.security_boot.controllers;

import org.example.security_boot.model.User;
import org.example.security_boot.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/user")
    public String userPage(Model model, Authentication authentication) {
        User userData = (User) authentication.getPrincipal();
        User user = userRepository.findById(userData.getId()).orElseThrow();
        model.addAttribute("user", user);
        return "user";
    }
}