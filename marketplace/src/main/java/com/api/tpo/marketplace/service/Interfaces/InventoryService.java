package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import com.api.tpo.marketplace.entity.Inventory;

public interface InventoryService {

    Inventory createInventory(Inventory inventory);

    Inventory getInventoryById(Long id);

    List<Inventory> getAllInventories();

    Inventory updateInventory(Long id, Inventory inventory);

    void deleteInventory(Long id);

}
