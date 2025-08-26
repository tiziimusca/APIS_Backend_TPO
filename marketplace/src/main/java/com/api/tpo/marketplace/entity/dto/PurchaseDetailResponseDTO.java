package com.api.tpo.marketplace.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseDetailResponseDTO {
    private Long purchaseDetailId;
    private Long purchaseId;
    private String publicationType;
    private int amount;
    private double unitPrice;
}