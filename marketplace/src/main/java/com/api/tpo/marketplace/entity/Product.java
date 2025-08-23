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
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    @Column(name = "productName", nullable = false, length = 100)
    private String productName;

    @Column(name = "description", nullable = false, length = 255)
    private String description;

    @Column(name = "cathegory", nullable = false)
    private String cathegory;
    
    @Column(name = "authorId", nullable = false)
    private Long authorId;

    @Column(name = "creationDate", nullable = false, length = 100)
    private Date creationDate;
   
    @Column(name = "technic", nullable = false, length = 50) //vendedor, comprador o admin
    private String technic;

    @Column(name = "pictureSate", nullable = false)
    private Boolean pictureSate;

}