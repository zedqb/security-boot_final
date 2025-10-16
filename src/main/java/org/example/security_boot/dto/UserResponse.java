package org.example.security_boot.dto;

import lombok.*;
import org.example.security_boot.model.Role;
import java.util.Set;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {

    private String name;
    private int age;
    private String email;
    private Set<Role> roles;
    private UUID id;
}