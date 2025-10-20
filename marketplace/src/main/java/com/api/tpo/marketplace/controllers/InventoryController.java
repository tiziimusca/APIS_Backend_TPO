package com.api.tpo.marketplace.controllers;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.tpo.marketplace.controllers.config.JwtService;
import com.api.tpo.marketplace.entity.Inventory;
import com.api.tpo.marketplace.entity.dto.InventoryRequestDTO;
import com.api.tpo.marketplace.entity.dto.InventoryResponseDTO;
import com.api.tpo.marketplace.service.Interfaces.InventoryService;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private JwtService jwtService;

    @PostMapping
    public ResponseEntity<InventoryResponseDTO> createInventory(@RequestBody InventoryRequestDTO dto) {
        InventoryResponseDTO created = inventoryService.createInventory(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InventoryResponseDTO> getInventoryById(@PathVariable Long id
,
            @RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);

        Inventory inventory = inventoryService.getInventoryEntityById(id);
        if (inventory == null) {
            return ResponseEntity.notFound().build();
        }

        Long ownerId = inventory.getUser().getUserId();
        if (!ownerId.equals(userIdFromToken) && !roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        InventoryResponseDTO dto = inventoryService.getInventoryById(id);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<Page<InventoryResponseDTO>> getAllInventories(Pageable pageable,
            @RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        String roleFromToken = jwtService.extractUserRole(jwt);

        if (!roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        return ResponseEntity.ok(inventoryService.getAllInventories(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InventoryResponseDTO> updateInventory(@PathVariable Long id,
            @RequestBody InventoryRequestDTO dto
,
            @RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);

        Inventory inventory = inventoryService.getInventoryEntityById(id);
        if (inventory == null) {
            return ResponseEntity.notFound().build();
        }

        Long ownerId = inventory.getUser().getUserId();
        if (!ownerId.equals(userIdFromToken) && !roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        InventoryResponseDTO updated = inventoryService.updateInventory(id, dto);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInventory(@PathVariable Long id,
    @RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);

        Inventory inventory = inventoryService.getInventoryEntityById(id);
        if (inventory == null) {
            return ResponseEntity.notFound().build();
        }

        Long ownerId = inventory.getUser().getUserId();
        if (!ownerId.equals(userIdFromToken) && !roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        inventoryService.deleteInventory(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<InventoryResponseDTO>> getInventoriesByUserId(@PathVariable Long userId) {
        List<InventoryResponseDTO> inventories = inventoryService.getInventoriesByUserId(userId);
        if (inventories != null && !inventories.isEmpty()) {
            return ResponseEntity.ok(inventories);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/stock/asc")
    public ResponseEntity<List<InventoryResponseDTO>> getInventoriesByStockAsc() {
        List<InventoryResponseDTO> inventories = inventoryService.findAllByOrderByStockAsc();
        if (inventories != null && !inventories.isEmpty()) {
            return ResponseEntity.ok(inventories);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/stock/desc")
    public ResponseEntity<List<InventoryResponseDTO>> getInventoriesByStockDesc() {
        List<InventoryResponseDTO> inventories = inventoryService.findAllByOrderByStockDesc();
        if (inventories != null && !inventories.isEmpty()) {
            return ResponseEntity.ok(inventories);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/user/{userId}/product/{productId}")
    public ResponseEntity<InventoryResponseDTO> getInventoryByUserIdAndProductId(
            @PathVariable Long userId,
            @PathVariable Long productId,
            @RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);

        if (!userId.equals(userIdFromToken) && !roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        InventoryResponseDTO dto = inventoryService.getInventoryByUserIdAndProductId(userId, productId);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        }
        return ResponseEntity.notFound().build();
    }

}
