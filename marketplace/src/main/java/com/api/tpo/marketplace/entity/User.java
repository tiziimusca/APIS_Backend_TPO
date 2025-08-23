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
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "apellido", nullable = false, length = 100)
    private String apellido;

    @Column(name = "fotoPerfil",nullable = false, length = 255)
    private String fotoPerfil;

    @Column(name = "email", nullable = false, length = 100, unique = true)
    private String email;
    
    @Column(name = "password", nullable = false, length = 100)
    private String password;


    @Column(name = "fechaNacimiento", nullable = false, length = 100)
    private Date fechaNacimiento;

   
    @Column(name = "tipoUsuaio", nullable = false, length = 50) //vendedor, comprador o admin
    private String tipoUsuario;

    @Column(name = "verificado", nullable = false)
    private Boolean verificado;

}