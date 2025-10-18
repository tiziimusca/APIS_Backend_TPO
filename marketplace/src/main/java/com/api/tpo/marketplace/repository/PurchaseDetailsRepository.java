package com.api.tpo.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.tpo.marketplace.entity.PurchaseDetail;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface PurchaseDetailsRepository extends JpaRepository<PurchaseDetail, Long> {
    Page<PurchaseDetail> findByPurchase_Buyer_UserId(Long userId, Pageable pageable);
}
