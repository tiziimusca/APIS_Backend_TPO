package com.api.tpo.marketplace.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseDetailRequestDTO {
    private Long purchaseId;
    private Long publicationId;
    private int amount;
    private double unitPrice;
}
