package com.api.tpo.marketplace.entity.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PublicationResponseDTO {
    private Long publicationId;
    private String productName;
    private String authorName;
    private double price;
    private boolean state;
    private int discount;
    private LocalDate publicationDate;
    private String publicationType;
    private String productPicture;
    private int stock;
}