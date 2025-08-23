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
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    @Column(name = "nombreProducto", nullable = false, length = 100)
    private String nombreProducto;

    @Column(name = "descripcion", nullable = false, length = 255)
    private String descripcion;

    @Column(name = "categoria", nullable = false)
    private String categoria;
    
    @Column(name = "authorId", nullable = false)
    private Long authorId;

    @Column(name = "fecha", nullable = false, length = 100)
    private Date fecha;
   
    @Column(name = "tecnica", nullable = false, length = 50) //vendedor, comprador o admin
    private String tecnica;

    @Column(name = "estadoObra", nullable = false)
    private Boolean estadoObra;

}