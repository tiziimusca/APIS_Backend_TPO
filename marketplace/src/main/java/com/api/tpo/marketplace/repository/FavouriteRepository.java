package com.api.tpo.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.tpo.marketplace.entity.Favourite;

@Repository
public interface FavouriteRepository extends JpaRepository<Favourite, Long> {
    // Repository methods for Author entity
}
