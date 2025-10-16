package org.example.security_boot.controllers;

import org.example.security_boot.dto.*;
import org.example.security_boot.service.UserService;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserRestController {

    private final UserService userService;

    public UserRestController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public GetUsersResponse getUsers() {
        return userService.getUsers();
    }

    @PostMapping
    public CreateUserResponse createUser(@RequestBody CreateUserRequest request) {
        return userService.createUser(request);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable("id") UUID id) {
        userService.deleteById(id);
    }

    @GetMapping("/{id}")
    public UserResponse getUser(@PathVariable("id") UUID id) {
        return userService.getUser(id);
    }

    @PutMapping("/{id}")
    public UserUpdateResponse updateUser(@RequestBody UserUpdateRequest request, @PathVariable UUID id) {
        return userService.updateUser(id, request);
    }
}