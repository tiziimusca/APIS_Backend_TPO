package com.api.tpo.marketplace.controllers.auth;

import java.time.LocalDate;

import com.api.tpo.marketplace.entity.Role;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {
    private String name;
    private String surname;
    private String prophilePhoto;
    private String email;
    private String password;
    private LocalDate birthDate;
    private Role role; // USER, ADMIN, CRITIC
    private Boolean verification;
}
