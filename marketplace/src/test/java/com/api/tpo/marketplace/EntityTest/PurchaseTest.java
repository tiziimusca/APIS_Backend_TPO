package com.api.tpo.marketplace.EntityTest;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import com.api.tpo.marketplace.entity.Purchase;
import com.api.tpo.marketplace.entity.User;

import java.time.LocalDate;
import java.util.List;

class PurchaseTest {

    @Test
    void testConstructorAndGettersSetters() {
        User buyer = new User();
        LocalDate date = LocalDate.of(2024, 5, 20);

        Purchase purchase = new Purchase();
        purchase.setPurchaseId(1L);
        purchase.setBuyer(buyer);
        purchase.setTotalAmount(5000);
        purchase.setPurchaseState("COMPLETED");
        purchase.setMailingAddress("LeonardoDaVinci@gmail.com");
        purchase.setDate(date);
        purchase.setPaymentMethod("Tarjeta");

        assertEquals(1L, purchase.getPurchaseId());
        assertEquals(buyer, purchase.getBuyer());
        assertEquals(5000, purchase.getTotalAmount());
        assertEquals("COMPLETED", purchase.getPurchaseState());
        assertEquals("LeonardoDaVinci@gmail.com", purchase.getMailingAddress());
        assertEquals(date, purchase.getDate());
        assertEquals("Tarjeta", purchase.getPaymentMethod());
    }

    @Test
    void testAllArgsConstructor() {
        User buyer = new User();
        LocalDate date = LocalDate.now();

        Purchase purchase = new Purchase(
                2L, buyer, 10000, "PENDING", "LeonardoDaVinci@gmail.com",
                date, "Transferencia", List.of()
        );

        assertEquals(2L, purchase.getPurchaseId());
        assertEquals("PENDING", purchase.getPurchaseState());
        assertEquals("LeonardoDaVinci@gmail.com", purchase.getMailingAddress());
    }
}
