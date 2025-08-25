package com.api.tpo.marketplace.entity;

import java.sql.Date;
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
@Table(name = "publications")
public class Publication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long publicationId;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(name = "price", nullable = false, length = 255)
    private double price;

    @Column(name = "state", nullable = false)
    private boolean state;
    
    @Column(name = "discount", nullable = false)
    private int discount;

    @Column(name = "publicationDate", nullable = false, length = 100)
    private Date publicationDate;
   
    @Column(name = "publicationType", nullable = false, length = 50) 
    private String publicationType;

    @OneToMany(mappedBy = "publication")
    private List<Comment> comments;

    @OneToMany(mappedBy = "publication")
    private List<PurchaseDetail> purchaseDetails;

    @OneToMany(mappedBy = "publication")
    private List<Favourite> favourites;

}
