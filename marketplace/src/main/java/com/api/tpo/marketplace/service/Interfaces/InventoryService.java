package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.api.tpo.marketplace.entity.Inventory;
import com.api.tpo.marketplace.entity.dto.InventoryRequestDTO;
import com.api.tpo.marketplace.entity.dto.InventoryResponseDTO;

public interface InventoryService {

    InventoryResponseDTO createInventory(InventoryRequestDTO dto);

    InventoryResponseDTO getInventoryById(Long id);

    Page<InventoryResponseDTO> getAllInventories(Pageable pageable);

    InventoryResponseDTO updateInventory(Long id, InventoryRequestDTO dto);

    void deleteInventory(Long id);

    List<InventoryResponseDTO> getInventoriesByUserId(Long userId);

    List<InventoryResponseDTO> findAllByOrderByStockAsc();

    List<InventoryResponseDTO> findAllByOrderByStockDesc();

    Inventory getInventoryEntityById(Long id);

    boolean userOwnsProduct(Long productId, Long userId);

    // nuevo: obtener Inventory por userId y productId
    InventoryResponseDTO getInventoryByUserIdAndProductId(Long userId, Long productId);
}
