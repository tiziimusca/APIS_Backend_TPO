package com.api.tpo.marketplace.EntityTest;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import com.api.tpo.marketplace.entity.Product;
import com.api.tpo.marketplace.entity.Publication;

import java.time.LocalDate;
import java.util.List;

class PublicationTest {

    @Test
    void testConstructorAndGettersSetters() {
        Product product = new Product();
        LocalDate date = LocalDate.of(2023, 1, 1);

        Publication pub = new Publication();
        pub.setPublicationId(1L);
        pub.setProduct(product);
        pub.setPrice(1200.50);
        pub.setState(true);
        pub.setDiscount(10);
        pub.setPublicationDate(date);
        pub.setPublicationType("Venta");

        assertEquals(1L, pub.getPublicationId());
        assertEquals(product, pub.getProduct());
        assertEquals(1200.50, pub.getPrice());
        assertTrue(pub.isState());
        assertEquals(10, pub.getDiscount());
        assertEquals(date, pub.getPublicationDate());
        assertEquals("Venta", pub.getPublicationType());
    }

    @Test
    void testAllArgsConstructor() {
        Product product = new Product();
        LocalDate date = LocalDate.now();

        Publication pub = new Publication(
                2L, product, 3000.0, false, 20, date,
                "Venta", List.of(), List.of(), List.of()
        );

        assertEquals(2L, pub.getPublicationId());
        assertEquals("Venta", pub.getPublicationType());
        assertEquals(20, pub.getDiscount());
    }
}

