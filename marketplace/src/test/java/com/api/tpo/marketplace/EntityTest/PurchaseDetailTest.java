package com.api.tpo.marketplace.EntityTest;


import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import com.api.tpo.marketplace.entity.Publication;
import com.api.tpo.marketplace.entity.Purchase;
import com.api.tpo.marketplace.entity.PurchaseDetail;

class PurchaseDetailTest {

    @Test
    void testConstructorAndGettersSetters() {
        Purchase purchase = new Purchase();
        Publication pub = new Publication();

        PurchaseDetail detail = new PurchaseDetail();
        detail.setPurchaseDetailId(1L);
        detail.setPurchase(purchase);
        detail.setPublication(pub);
        detail.setAmount(3);
        detail.setUnitPrice(1500.75);

        assertEquals(1L, detail.getPurchaseDetailId());
        assertEquals(purchase, detail.getPurchase());
        assertEquals(pub, detail.getPublication());
        assertEquals(3, detail.getAmount());
        assertEquals(1500.75, detail.getUnitPrice());
    }

    @Test
    void testAllArgsConstructor() {
        Purchase purchase = new Purchase();
        Publication pub = new Publication();

        PurchaseDetail detail = new PurchaseDetail(2L, purchase, pub, 5, 2000.0);

        assertEquals(2L, detail.getPurchaseDetailId());
        assertEquals(5, detail.getAmount());
        assertEquals(2000.0, detail.getUnitPrice());
    }
}
