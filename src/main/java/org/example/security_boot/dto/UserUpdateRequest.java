package org.example.security_boot.dto;

import lombok.*;
import org.example.security_boot.model.Role;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserUpdateRequest {

    private String email;
    private String name;
    private Integer age;
    private String password;
    private Set<Role> roles;
}