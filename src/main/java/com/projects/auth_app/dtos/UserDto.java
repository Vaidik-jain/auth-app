package com.projects.auth_app.dtos;

import com.projects.auth_app.entities.Provider;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {

    private UUID id;
    private String name;
    private String email;
    private String password;
    private boolean enable=true;
    private LocalDateTime created_At;
    private LocalDateTime updated_At;
    private Provider provider=Provider.Local;
    private Set<RoleDto> roles = new HashSet<>();
}
