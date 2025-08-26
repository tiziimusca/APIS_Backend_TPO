package com.api.tpo.marketplace.entity.dto;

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
    private List<String> productNames; // devuelvo nombres, no todo el objeto Product
}
