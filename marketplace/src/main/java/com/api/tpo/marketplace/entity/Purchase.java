package com.api.tpo.marketplace.entity;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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
@Table(name = "purchases")
public class Purchase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long purchaseId;

    @ManyToOne
    @JoinColumn(name = "buyer_id", nullable = false)
    private User buyer;

    @Column(name = "totalAmount", nullable = false, length = 255)
    private int totalAmount;

    @Column(name = "purchaseState", nullable = false)
    private String purchaseState;

    @Column(name = "mailingAddress", nullable = false)
    private String mailingAddress;

    @Column(name = "date", nullable = false, length = 100)
    private LocalDate date;

    @Column(name = "paymentMethod", nullable = false, length = 50)
    private String paymentMethod;

    @OneToMany(mappedBy = "purchase")
    private List<PurchaseDetail> purchaseDetails;

}
