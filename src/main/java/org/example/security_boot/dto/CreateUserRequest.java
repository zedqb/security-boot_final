package org.example.security_boot.dto;

import lombok.*;
import org.example.security_boot.model.Role;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateUserRequest {

    private String email;
    private String password;
    private String name;
    private int age;
    private Set<Role> roles;
}