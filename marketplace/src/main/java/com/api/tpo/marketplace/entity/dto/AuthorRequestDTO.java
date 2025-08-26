package com.api.tpo.marketplace.entity.dto;

import java.sql.Date;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuthorRequestDTO {
    private String name;
    private String surname;
    private String bio;
    private Date birthDate;
    private Date deathDate;
    private String nationality;
    private String birthPlace;
    private List<Long> productIds; // relación con productos existentes
}
