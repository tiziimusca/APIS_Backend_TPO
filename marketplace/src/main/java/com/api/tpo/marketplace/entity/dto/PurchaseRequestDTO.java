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
public class PurchaseRequestDTO {
    private Long buyerId;
    private int totalAmount;
    private String purchaseState;
    private String mailingAddress;
    private LocalDate date;
    private String paymentMethod;
    private List<Long> purchaseDetailIds;
}
