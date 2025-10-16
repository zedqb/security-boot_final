package org.example.security_boot.service;

import org.example.security_boot.dto.*;
import org.example.security_boot.model.User;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserService {

    List<User> findAll();

    Optional<User> findById(UUID id);

    void save(User user);

    void deleteById(UUID id);

    GetUsersResponse getUsers();

    CreateUserResponse createUser(CreateUserRequest request);

    UserResponse getUser(UUID id);

    UserUpdateResponse updateUser(UUID id, UserUpdateRequest request);
}