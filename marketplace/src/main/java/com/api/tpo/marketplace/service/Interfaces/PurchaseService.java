package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.api.tpo.marketplace.entity.Purchase;
import com.api.tpo.marketplace.entity.dto.PurchaseRequestDTO;
import com.api.tpo.marketplace.entity.dto.PurchaseResponseDTO;

public interface PurchaseService {
    PurchaseResponseDTO createPurchase(PurchaseRequestDTO purchase);

    PurchaseResponseDTO getPurchaseById(Long id);

    Page<PurchaseResponseDTO> getAllPurchases(Pageable pageable);

    PurchaseResponseDTO updatePurchase(Long id, PurchaseRequestDTO purchase);

    void deletePurchase(Long id);

    List<PurchaseResponseDTO> getPurchasesByUserId(Long userId);

    List<PurchaseResponseDTO> getPurchasesByState(String state);

    Purchase getPurchaseEntityById(Long id);
}
