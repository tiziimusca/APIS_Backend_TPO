package com.api.tpo.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.tpo.marketplace.entity.Verification;

@Repository
public interface VerificationRepository extends JpaRepository<Verification, Long> {
    // Repository methods for Author entity
}
