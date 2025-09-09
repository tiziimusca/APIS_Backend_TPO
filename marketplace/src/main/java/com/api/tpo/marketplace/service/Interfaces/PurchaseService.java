package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import com.api.tpo.marketplace.entity.dto.PurchaseRequestDTO;
import com.api.tpo.marketplace.entity.dto.PurchaseResponseDTO;

public interface PurchaseService {
    PurchaseResponseDTO createPurchase(PurchaseRequestDTO purchase);

    PurchaseResponseDTO getPurchaseById(Long id);

    List<PurchaseResponseDTO> getAllPurchases();

    PurchaseResponseDTO updatePurchase(Long id, PurchaseRequestDTO purchase);

    void deletePurchase(Long id);

    List<PurchaseResponseDTO> getPurchasesByUserId(Long userId);

    List<PurchaseResponseDTO> getPurchasesByState(String state);
}
