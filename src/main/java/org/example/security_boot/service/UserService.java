package org.example.security_boot.service;

import org.example.security_boot.model.User;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserService {

    List<User> findAll();

    Optional<User> findById(UUID id);

    void save(User user);

    void deleteById(UUID id);
}
