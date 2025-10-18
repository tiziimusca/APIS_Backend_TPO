package com.api.tpo.marketplace.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FavouriteResponseDTO {
    private Long favouriteId;
    private String userName;
    private String publicationType;
    private Long publicationId;
    private double price;
    private String publicationPicture;
    private String productName;
    private String authorName;

}
