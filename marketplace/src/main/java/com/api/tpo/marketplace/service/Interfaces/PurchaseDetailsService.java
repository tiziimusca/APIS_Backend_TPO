package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import com.api.tpo.marketplace.entity.dto.PurchaseDetailRequestDTO;
import com.api.tpo.marketplace.entity.dto.PurchaseDetailResponseDTO;

public interface PurchaseDetailsService {

    PurchaseDetailResponseDTO createPurchaseDetail(PurchaseDetailRequestDTO purchaseDetail);

    PurchaseDetailResponseDTO getPurchaseDetailById(Long id);

    List<PurchaseDetailResponseDTO> getAllPurchaseDetails();

    PurchaseDetailResponseDTO updatePurchaseDetail(Long id, PurchaseDetailRequestDTO purchaseDetail);

    void deletePurchaseDetail(Long id);

}
