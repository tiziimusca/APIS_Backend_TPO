package com.api.tpo.marketplace.service.Implementations;

import java.util.List;

import org.springframework.stereotype.Service;

import com.api.tpo.marketplace.entity.Inventory;
import com.api.tpo.marketplace.entity.User;
import com.api.tpo.marketplace.entity.Product;
import com.api.tpo.marketplace.entity.dto.InventoryRequestDTO;
import com.api.tpo.marketplace.entity.dto.InventoryResponseDTO;
import com.api.tpo.marketplace.repository.InventoryRepository;
import com.api.tpo.marketplace.repository.ProductRepository;
import com.api.tpo.marketplace.repository.UserRepository;
import com.api.tpo.marketplace.service.Interfaces.InventoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;



    @Override
    public InventoryResponseDTO createInventory(InventoryRequestDTO dto) {
        if (dto.getUserId() == null) {
            throw new RuntimeException("User ID is required");
        }
        if (dto.getProductId() == null) {
            throw new RuntimeException("Product ID is required");
        }

        Inventory inventory = new Inventory();
        inventory.setStock(dto.getStock());

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        inventory.setUser(user);

        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));
        inventory.setProduct(product);

        Inventory saved = inventoryRepository.save(inventory);
        return mapToResponse(saved);
    }


    @Override
    public InventoryResponseDTO getInventoryById(Long id) {
        return inventoryRepository.findById(id)
                .map(this::mapToResponse)
                .orElse(null);
    }

    @Override
    public List<InventoryResponseDTO> getAllInventories() {
        return inventoryRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public InventoryResponseDTO updateInventory(Long id, InventoryRequestDTO dto) {
        return inventoryRepository.findById(id).map(existing -> {
            existing.setStock(dto.getStock());

            if (dto.getUserId() != null) {
                User user = userRepository.findById(dto.getUserId()).orElse(null);
                existing.setUser(user);
            }

            if (dto.getProductId() != null) {
                Product product = productRepository.findById(dto.getProductId()).orElse(null);
                existing.setProduct(product);
            }

            Inventory updated = inventoryRepository.save(existing);
            return mapToResponse(updated);
        }).orElse(null);
    }

    @Override
    public void deleteInventory(Long id) {
        if (inventoryRepository.existsById(id)) {
            inventoryRepository.deleteById(id);
        }
    }

    private InventoryResponseDTO mapToResponse(Inventory inventory) {
    InventoryResponseDTO dto = new InventoryResponseDTO();
    dto.setInventoryId(inventory.getInventoryId());
    dto.setStock(inventory.getStock());

    if (inventory.getUser() != null) {
        dto.setUserName(inventory.getUser().getName()); 
    }

    if (inventory.getProduct() != null) {
        dto.setProductName(inventory.getProduct().getProductName()); 
    }

    return dto;
}
}