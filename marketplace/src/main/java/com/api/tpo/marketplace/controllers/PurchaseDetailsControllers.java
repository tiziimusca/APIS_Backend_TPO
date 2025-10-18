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

import com.api.tpo.marketplace.entity.PurchaseDetail;
import com.api.tpo.marketplace.entity.dto.PurchaseDetailRequestDTO;
import com.api.tpo.marketplace.entity.dto.PurchaseDetailResponseDTO;
import com.api.tpo.marketplace.service.Interfaces.PurchaseDetailsService;
import com.api.tpo.marketplace.controllers.config.JwtService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@RestController
@RequestMapping("/purchase-details")
public class PurchaseDetailsControllers {

    @Autowired
    private PurchaseDetailsService purchaseDetailsService;

    @Autowired
    private JwtService jwtService;

    @PostMapping
    public ResponseEntity<PurchaseDetailResponseDTO> createPurchaseDetail(
            @RequestBody PurchaseDetailRequestDTO purchaseDetail) {
        PurchaseDetailResponseDTO created = purchaseDetailsService.createPurchaseDetail(purchaseDetail);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("{id}")
    public ResponseEntity<PurchaseDetailResponseDTO> getPurchaseDetail(@PathVariable Long id,
            @RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);

        PurchaseDetail purchaseDetailEnt = purchaseDetailsService.getPurchaseDetailEntityById(id);
        if (purchaseDetailEnt == null || purchaseDetailEnt.getPurchase() == null) {
            return ResponseEntity.notFound().build();
        }

        Long userId = purchaseDetailEnt.getPurchase().getBuyer().getUserId();
        if (userId != userIdFromToken && !roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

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
            @RequestBody PurchaseDetailRequestDTO purchaseDetail,
            @RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);

        PurchaseDetail purchaseDetailEnt = purchaseDetailsService.getPurchaseDetailEntityById(id);
        if (purchaseDetailEnt == null || purchaseDetailEnt.getPurchase() == null) {
            return ResponseEntity.notFound().build();
        }

        Long userId = purchaseDetailEnt.getPurchase().getBuyer().getUserId();
        if (userId != userIdFromToken && !roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        PurchaseDetailResponseDTO updated = purchaseDetailsService.updatePurchaseDetail(id, purchaseDetail);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePurchaseDetail(@PathVariable Long id,
            @RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);

        PurchaseDetail purchaseDetailEnt = purchaseDetailsService.getPurchaseDetailEntityById(id);
        if (purchaseDetailEnt == null || purchaseDetailEnt.getPurchase() == null) {
            return ResponseEntity.notFound().build();
        }

        Long userId = purchaseDetailEnt.getPurchase().getBuyer().getUserId();
        if (userId != userIdFromToken && !roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        purchaseDetailsService.deletePurchaseDetail(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<Page<PurchaseDetailResponseDTO>> getPurchaseDetailsByUserId(
            @RequestHeader("Authorization") String token,
            @PathVariable Long userId,
            Pageable pageable) {

        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);

        Page<PurchaseDetailResponseDTO> dtos = purchaseDetailsService.getPurchaseDetailsByUserId(userIdFromToken,
                pageable);
        return ResponseEntity.ok(dtos);
    }
}
