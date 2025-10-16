package org.example.security_boot.dto;

import lombok.*;
import org.example.security_boot.model.Role;
import java.util.Set;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {

    private String username;
    private Set<Role> roles;
    private UUID id;
}