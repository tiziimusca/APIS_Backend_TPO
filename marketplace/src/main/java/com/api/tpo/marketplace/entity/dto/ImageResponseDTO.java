package com.api.tpo.marketplace.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ImageResponseDTO {
    private Long imageId;
    private String imageUrl;
    private String productName;
}