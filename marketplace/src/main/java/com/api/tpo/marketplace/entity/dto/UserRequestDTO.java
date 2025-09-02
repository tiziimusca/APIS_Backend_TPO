package com.api.tpo.marketplace.entity.dto;

import java.time.LocalDate;

import com.api.tpo.marketplace.entity.Role;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDTO {
    private String name;
    private String surname;
    private String prophilePhoto;
    private String email;
    private String password;
    private LocalDate birthDate;
    private Role role;
    private Boolean verification;
}
