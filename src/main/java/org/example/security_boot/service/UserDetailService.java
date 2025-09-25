package org.example.security_boot.service;

import jakarta.annotation.PostConstruct;
import org.example.security_boot.model.Role;
import org.example.security_boot.model.User;
import org.example.security_boot.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserDetailService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserDetailService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostConstruct
    public void init() {
        if (userRepository.findByEmail("qwerty@gmail.com").isEmpty()) {
            userRepository.save(
                    User.builder()
                            .email("qwerty@gmail.com")
                            .password(passwordEncoder.encode("qwerty"))
                            .role(Role.USER)
                            .build()
            );
        }

        if (userRepository.findByEmail("asdfg@gmail.com").isEmpty()) {
            userRepository.save(
                    User.builder()
                            .email("asdfg@gmail.com")
                            .password(passwordEncoder.encode("admin"))
                            .role(Role.USER)
                            .role(Role.ADMIN)
                            .build()
            );
        }
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));
    }
}
