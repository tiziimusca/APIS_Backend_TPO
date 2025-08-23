package com.api.tpo.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.tpo.marketplace.entity.PurchaseDetail;

@Repository
public interface PurchaseDetailsRepository extends JpaRepository<PurchaseDetail, Long>{
    // Custom query methods can be defined here
}
