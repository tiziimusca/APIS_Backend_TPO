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
public class PurchaseResponseDTO {
    private Long purchaseId;
    private String buyerName;
    private int totalAmount;
    private String purchaseState;
    private String mailingAddress;
    private LocalDate date;
    private String paymentMethod;
}