package com.api.tpo.marketplace.entity;
import java.sql.Date;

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
@Table(name = "Purchase")
public class Purchase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long purchaseId;

    @Column(name = "buyerId", nullable = false, length = 100)
    private Long buyerId;

    @Column(name = "totalAmount", nullable = false, length = 255)
    private int totalAmount;

    @Column(name = "purchaseState", nullable = false)
    private String purchaseState;
    
    @Column(name = "mailingAddress", nullable = false)
    private String mailingAddress;

    @Column(name = "date", nullable = false, length = 100)
    private Date date;
   
    @Column(name = "paymentMethod", nullable = false, length = 50) 
    private String paymentMethod;

}
