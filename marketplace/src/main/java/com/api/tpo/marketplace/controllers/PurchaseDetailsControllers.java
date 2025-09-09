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

import com.api.tpo.marketplace.entity.dto.PurchaseDetailRequestDTO;
import com.api.tpo.marketplace.entity.dto.PurchaseDetailResponseDTO;
import com.api.tpo.marketplace.service.Interfaces.PurchaseDetailsService;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/purchase-details")
public class PurchaseDetailsControllers {

    @Autowired
    private PurchaseDetailsService purchaseDetailsService;

    @PostMapping
    public ResponseEntity<PurchaseDetailResponseDTO> createPurchaseDetail(
            @RequestBody PurchaseDetailRequestDTO purchaseDetail) {
        PurchaseDetailResponseDTO created = purchaseDetailsService.createPurchaseDetail(purchaseDetail);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("{id}")
    public ResponseEntity<PurchaseDetailResponseDTO> getPurchaseDetail(@PathVariable Long id) {
        PurchaseDetailResponseDTO purchaseDetail = purchaseDetailsService.getPurchaseDetailById(id);
        if (purchaseDetail != null) {
            return ResponseEntity.ok(purchaseDetail);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<Page<PurchaseDetailResponseDTO>> getAllPurchaseDetails(Pageable pageable) {
        return ResponseEntity.ok(purchaseDetailsService.getAllPurchaseDetails(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PurchaseDetailResponseDTO> updatePurchaseDetail(@PathVariable Long id,
            @RequestBody PurchaseDetailRequestDTO purchaseDetail) {
        PurchaseDetailResponseDTO updated = purchaseDetailsService.updatePurchaseDetail(id, purchaseDetail);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePurchaseDetail(@PathVariable Long id) {
        purchaseDetailsService.deletePurchaseDetail(id);
        return ResponseEntity.noContent().build();
    }
}
