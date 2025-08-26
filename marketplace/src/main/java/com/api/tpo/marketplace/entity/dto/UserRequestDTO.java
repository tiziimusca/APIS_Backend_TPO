package com.api.tpo.marketplace.entity.dto;

import java.sql.Date;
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
    private Date birthDate;
    private String userType;
    private Boolean verification;
}
