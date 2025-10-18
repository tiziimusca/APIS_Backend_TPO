package com.api.tpo.marketplace.service.Interfaces;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.api.tpo.marketplace.entity.PurchaseDetail;
import com.api.tpo.marketplace.entity.dto.PurchaseDetailRequestDTO;
import com.api.tpo.marketplace.entity.dto.PurchaseDetailResponseDTO;

public interface PurchaseDetailsService {

    PurchaseDetailResponseDTO createPurchaseDetail(PurchaseDetailRequestDTO purchaseDetail);

    PurchaseDetailResponseDTO getPurchaseDetailById(Long id);

    Page<PurchaseDetailResponseDTO> getAllPurchaseDetails(Pageable pageable);

    PurchaseDetailResponseDTO updatePurchaseDetail(Long id, PurchaseDetailRequestDTO purchaseDetail);

    void deletePurchaseDetail(Long id);

    PurchaseDetail getPurchaseDetailEntityById(Long id);

    Page<PurchaseDetailResponseDTO> getPurchaseDetailsByUserId(Long userId, Pageable pageable);
}
