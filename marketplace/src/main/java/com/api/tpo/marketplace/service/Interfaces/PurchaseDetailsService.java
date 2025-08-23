package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import com.api.tpo.marketplace.entity.PurchaseDetail;

public interface PurchaseDetailsService {

    PurchaseDetail createPurchaseDetail(PurchaseDetail purchaseDetail);

    PurchaseDetail getPurchaseDetailById(Long id);

    List<PurchaseDetail> getAllPurchaseDetails();

    PurchaseDetail updatePurchaseDetail(Long id, PurchaseDetail purchaseDetail);

    void deletePurchaseDetail(Long id);

}
