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
public class ProductRequestDTO {
    private String productName;
    private String description;
    private String cathegory;
    private Long authorId; // relación con Author
    private LocalDate creationDate;
    private String technic;
    private String pictureState;
    private List<Long> imageIds;
}
