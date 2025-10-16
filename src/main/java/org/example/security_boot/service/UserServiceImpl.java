package org.example.security_boot.service;

import org.example.security_boot.dto.*;
import org.example.security_boot.model.User;
import org.example.security_boot.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> findById(UUID id) {
        return userRepository.findById(id);
    }

    @Override
    public void save(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
    }

    @Override
    public void deleteById(UUID id) {
        userRepository.deleteById(id);
    }

    @Override
    public GetUsersResponse getUsers() {
        List<User> users = userRepository.findAll();
        List<GetUsersResponse.User> userResponses = users.stream()
                .map(user -> GetUsersResponse.User.builder()
                        .email(user.getEmail())
                        .id(user.getId())
                        .roles((user.getRoles()))
                        .build())
                .toList();
        return new GetUsersResponse(userResponses);
    }

    @Override
    public CreateUserResponse createUser(CreateUserRequest request) {
        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .age(request.getAge())
                .name(request.getName())
                .roles((request.getRoles()))
                .build();
        User userSaved = userRepository.save(user);
        return new CreateUserResponse(userSaved.getId());
    }

    @Override
    public UserResponse getUser(UUID id) {
        User found = userRepository.findById(id).orElseThrow();
        return UserResponse.builder()
                .email(found.getEmail())
                .age(found.getAge())
                .name(found.getName())
                .roles(found.getRoles())
                .id(found.getId())
                .build();
    }

    @Override
    public UserUpdateResponse updateUser(UUID id, UserUpdateRequest request) {
        User updated = userRepository.findById(id).orElseThrow();
        updated.setEmail(request.getEmail());
        updated.setAge(request.getAge());
        updated.setName(request.getName());
        updated.setPassword(passwordEncoder.encode(request.getPassword()));
        updated.setRoles(updated.getRoles());

        User userUpdated = userRepository.save(updated);

        return new UserUpdateResponse(userUpdated.getId());
    }
}
