package com.api.tpo.marketplace.EntityTest;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import com.api.tpo.marketplace.entity.Product;
import com.api.tpo.marketplace.entity.User;
import com.api.tpo.marketplace.entity.Verification;

import java.time.LocalDate;

class VerificationTest {

    @Test
    void testConstructorAndGettersSetters() {
        Product product = new Product();
        User critic = new User();
        LocalDate date = LocalDate.of(2024, 3, 10);

        Verification v = new Verification();
        v.setVerificationId(1L);
        v.setProduct(product);
        v.setCritic(critic);
        v.setStatus("APPROVED");
        v.setVerificationDate(date);
        v.setDescription("Obra verificada con autenticidad");

        assertEquals(1L, v.getVerificationId());
        assertEquals(product, v.getProduct());
        assertEquals(critic, v.getCritic());
        assertEquals("APPROVED", v.getStatus());
        assertEquals(date, v.getVerificationDate());
        assertEquals("Obra verificada con autenticidad", v.getDescription());
    }

    @Test
    void testAllArgsConstructor() {
        Product product = new Product();
        User critic = new User();
        LocalDate date = LocalDate.now();

        Verification v = new Verification(2L, product, critic, "REJECTED", date, "No es original");

        assertEquals(2L, v.getVerificationId());
        assertEquals("REJECTED", v.getStatus());
        assertEquals("No es original", v.getDescription());
    }
}

