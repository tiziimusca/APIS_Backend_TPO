package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import com.api.tpo.marketplace.entity.Purchase;

public interface PurchaseService {
    Purchase createPurchase(Purchase purchase);

    Purchase getPurchaseById(Long id);

    List<Purchase> getAllPurchases();

    Purchase updatePurchase(Long id, Purchase purchase);
    
    void deletePurchase(Long id);
}
