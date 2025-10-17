package com.api.tpo.marketplace.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InventoryResponseDTO {
    private Long inventoryId;
    private String userName;
    private String productName;
    private int stock;
    private int productId;
}