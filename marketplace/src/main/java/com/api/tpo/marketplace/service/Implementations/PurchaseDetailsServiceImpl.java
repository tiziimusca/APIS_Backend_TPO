package com.api.tpo.marketplace.service.Implementations;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.tpo.marketplace.entity.PurchaseDetail;
import com.api.tpo.marketplace.repository.PurchaseDetailsRepository;
import com.api.tpo.marketplace.service.Interfaces.PurchaseDetailsService;

@Service
public class PurchaseDetailsServiceImpl implements PurchaseDetailsService {

    @Autowired
    private PurchaseDetailsRepository purchaseDetailsRepository;

    @Override
    public PurchaseDetail createPurchaseDetail(PurchaseDetail purchaseDetail) {
        return purchaseDetailsRepository.save(purchaseDetail);
    }

    @Override
    public PurchaseDetail getPurchaseDetailById(Long id) {
        return purchaseDetailsRepository.findById(id).orElse(null);
    }

    @Override
    public List<PurchaseDetail> getAllPurchaseDetails() {
        return purchaseDetailsRepository.findAll();
    }

    @Override
    public PurchaseDetail updatePurchaseDetail(Long id, PurchaseDetail purchaseDetail) {
        if (purchaseDetailsRepository.existsById(id)) {
            purchaseDetail.setPurchaseDetailId(id);
            return purchaseDetailsRepository.save(purchaseDetail);
        }
        return null;
    }

    @Override
    public void deletePurchaseDetail(Long id) {
        if (purchaseDetailsRepository.existsById(id)) {
            purchaseDetailsRepository.deleteById(id);
        }
    }
}

