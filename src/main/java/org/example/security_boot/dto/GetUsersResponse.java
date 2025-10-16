package org.example.security_boot.dto;

import lombok.*;
import org.example.security_boot.model.Role;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GetUsersResponse {

    private List<User> users;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class User {

        private String email;
        private UUID id;
        private Set<Role> roles;
    }
}