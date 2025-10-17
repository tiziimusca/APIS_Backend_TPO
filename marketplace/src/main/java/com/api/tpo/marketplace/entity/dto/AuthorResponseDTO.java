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
public class AuthorResponseDTO {
    private Long id;
    private String name;
    private String surname;
    private String nationality;
    private String birthPlace;
    private LocalDate birthDate;
    private LocalDate deathDate;
    private String bio;
    private List<String> productNames; // devuelvo nombres, no todo el objeto Product
}
