package com.api.tpo.marketplace.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.tpo.marketplace.entity.Inventory;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    List<Inventory> findByUserUserId(Long userId);

    List<Inventory> findAllByOrderByStockAsc();

    List<Inventory> findAllByOrderByStockDesc();

    boolean existsByProductProductIdAndUserUserId(Long productId, Long userId);
    
    Optional<Inventory> findByProductProductIdAndUserUserId(Long productId, Long userId);
    
}
