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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.tpo.marketplace.entity.dto.PurchaseRequestDTO;
import com.api.tpo.marketplace.entity.dto.PurchaseResponseDTO;
import com.api.tpo.marketplace.service.Interfaces.PurchaseService;

@RestController
@RequestMapping("/purchases")
public class PurchaseController {

    @Autowired
    private PurchaseService purchaseService;

    @PostMapping
    public ResponseEntity<PurchaseResponseDTO> createPurchase(@RequestBody PurchaseRequestDTO dto) {
        PurchaseResponseDTO create = purchaseService.createPurchase(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(create);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PurchaseResponseDTO> getPurchaseById(@PathVariable Long id) {
        PurchaseResponseDTO purchase = purchaseService.getPurchaseById(id);
        if (purchase != null) {
            return ResponseEntity.ok(purchase);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<Page<PurchaseResponseDTO>> getAllPurchases(Pageable pageable) {
        return ResponseEntity.ok(purchaseService.getAllPurchases(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PurchaseResponseDTO> updatePurchase(@PathVariable Long id,
            @RequestBody PurchaseRequestDTO dto) {
        PurchaseResponseDTO updatedPurchase = purchaseService.updatePurchase(id, dto);
        if (updatedPurchase != null) {
            return ResponseEntity.ok(updatedPurchase);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePurchase(@PathVariable Long id) {
        purchaseService.deletePurchase(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<PurchaseResponseDTO>> getPurchasesByUserId(@PathVariable Long userId) {
        List<PurchaseResponseDTO> purchases = purchaseService.getPurchasesByUserId(userId);
        if (purchases != null && !purchases.isEmpty()) {
            return ResponseEntity.ok(purchases);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/state/{state}")
    public ResponseEntity<List<PurchaseResponseDTO>> getPurchasesByState(@PathVariable String state) {
        List<PurchaseResponseDTO> purchases = purchaseService.getPurchasesByState(state);
        if (purchases != null && !purchases.isEmpty()) {
            return ResponseEntity.ok(purchases);
        }
        return ResponseEntity.notFound().build();
    }
}
