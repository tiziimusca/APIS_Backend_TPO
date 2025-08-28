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
public class ProductResponseDTO {
    private Long productId;
    private String productName;
    private String description;
    private String cathegory;
    private String authorName; // en lugar de todo el Author
    private Date creationDate;
    private String technic;
    private Boolean pictureState;
    private List<String> imageUrls;
}
