package com.api.tpo.marketplace.entity.dto;

import java.time.LocalDate;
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
    private LocalDate birthDate;
    private LocalDate deathDate;
    private String nationality;
    private String birthPlace;
    private List<Long> productIds; // relación con productos existentes
}
