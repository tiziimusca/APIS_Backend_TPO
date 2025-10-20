package com.api.tpo.marketplace.service.Implementations;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.api.tpo.marketplace.entity.Inventory;
import com.api.tpo.marketplace.entity.User;
import com.api.tpo.marketplace.entity.Product;
import com.api.tpo.marketplace.entity.dto.InventoryRequestDTO;
import com.api.tpo.marketplace.entity.dto.InventoryResponseDTO;
import com.api.tpo.marketplace.exceptions.ResourceNotFoundException;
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
        Inventory inventory = new Inventory();
        inventory.setStock(dto.getStock());

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + dto.getUserId()));
        inventory.setUser(user);

        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + dto.getProductId()));
        inventory.setProduct(product);

        if (dto.getStock() <= 0) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.BAD_REQUEST,
                    "Stock must be positive.");
        }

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
    public Page<InventoryResponseDTO> getAllInventories(Pageable pageable) {
        return inventoryRepository.findAll(pageable).map(this::mapToResponse);
    }

    @Override
    public InventoryResponseDTO updateInventory(Long id, InventoryRequestDTO dto) {
        return inventoryRepository.findById(id).map(existing -> {
            existing.setStock(dto.getStock());

            if (dto.getStock() <= 0) {
                throw new org.springframework.web.server.ResponseStatusException(
                        org.springframework.http.HttpStatus.BAD_REQUEST,
                        "Stock must be positive.");
            }
            if (dto.getUserId() != null) {
                User user = userRepository.findById(dto.getUserId())
                        .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + dto.getUserId()));
                existing.setUser(user);
            }

            if (dto.getProductId() != null) {
                Product product = productRepository.findById(dto.getProductId()).orElseThrow(
                        () -> new ResourceNotFoundException("Product not found with id " + dto.getProductId()));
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
        dto.setProductId(inventory.getProduct().getProductId().intValue());

        if (inventory.getUser() != null) {
            dto.setUserName(inventory.getUser().getName());
        }

        if (inventory.getProduct() != null) {
            dto.setProductName(inventory.getProduct().getProductName());
        }

        return dto;
    }

    public List<InventoryResponseDTO> getInventoriesByUserId(Long userId) {
        return inventoryRepository.findByUserUserId(userId).stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<InventoryResponseDTO> findAllByOrderByStockAsc() {
        return inventoryRepository.findAllByOrderByStockAsc().stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<InventoryResponseDTO> findAllByOrderByStockDesc() {
        return inventoryRepository.findAllByOrderByStockDesc().stream()
                .map(this::mapToResponse)
                .toList();
    }

    public Inventory getInventoryEntityById(Long id) {
        return inventoryRepository.findById(id).orElse(null);
    }

    public boolean userOwnsProduct(Long productId, Long userId) {
        return inventoryRepository.existsByProductProductIdAndUserUserId(productId, userId);
    }

    @Override
    public InventoryResponseDTO getInventoryByUserIdAndProductId(Long userId, Long productId) {
        return inventoryRepository.findByProductProductIdAndUserUserId(productId, userId)
                .map(this::mapToResponse)
                .orElse(null);
    }

}
