package com.api.tpo.marketplace.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "PurchaseDetails")

public class PurchaseDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long purchaseDetailId;

    @Column(name = "purchaseId", nullable = false, length = 100)
    private Long purchaseId;

    @Column(name = "publicationId", nullable = false, length = 255)
    private Long publicationId;

    @Column(name = "amount", nullable = false)
    private int amount;

    @Column(name = "unitPrice", nullable = false)
    private double unitPrice;

}
