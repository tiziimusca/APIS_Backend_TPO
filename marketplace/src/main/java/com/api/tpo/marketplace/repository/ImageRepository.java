package com.api.tpo.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.tpo.marketplace.entity.Image;

@Repository
public interface ImageRepository extends JpaRepository<Image, Long> {
    // Repository methods for Author entity
}
