package com.api.tpo.marketplace.EntityTest;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import com.api.tpo.marketplace.entity.Inventory;
import com.api.tpo.marketplace.entity.Product;
import com.api.tpo.marketplace.entity.User;

class InventoryTest {

    @Test
    void testConstructorsAndGettersSetters() {
        User user = new User();
        Product product = new Product();

        Inventory inv = new Inventory();
        inv.setInventoryId(1L);
        inv.setUser(user);
        inv.setProduct(product);
        inv.setStock(5);

        assertEquals(1L, inv.getInventoryId());
        assertEquals(user, inv.getUser());
        assertEquals(product, inv.getProduct());
        assertEquals(5, inv.getStock());
    }

    @Test
    void testAllArgsConstructor() {
        User user = new User();
        Product product = new Product();

        Inventory inv = new Inventory(2L, user, product, 10);

        assertEquals(10, inv.getStock());
    }
}
