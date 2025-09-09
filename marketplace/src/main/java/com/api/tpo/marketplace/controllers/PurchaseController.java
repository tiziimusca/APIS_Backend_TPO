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
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.tpo.marketplace.controllers.config.JwtService;
import com.api.tpo.marketplace.entity.Purchase;
import com.api.tpo.marketplace.entity.dto.PurchaseRequestDTO;
import com.api.tpo.marketplace.entity.dto.PurchaseResponseDTO;
import com.api.tpo.marketplace.service.Interfaces.PurchaseService;

@RestController
@RequestMapping("/purchases")
public class PurchaseController {

    @Autowired
    private PurchaseService purchaseService;

    @Autowired
    private JwtService jwtService;

    @PostMapping
    public ResponseEntity<PurchaseResponseDTO> createPurchase(@RequestBody PurchaseRequestDTO dto) {
        PurchaseResponseDTO create = purchaseService.createPurchase(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(create);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PurchaseResponseDTO> getPurchaseById(@PathVariable Long id,
    @RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);

        Purchase purchaseEntity = purchaseService.getPurchaseEntityById(id);
        if (purchaseEntity == null) {
            return ResponseEntity.notFound().build();
        }

        Long buyerId = purchaseEntity.getBuyer().getUserId(); // Asegurate que getBuyer() retorna el User
        if (!buyerId.equals(userIdFromToken) && !roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        PurchaseResponseDTO dto = purchaseService.getPurchaseById(id);
        return ResponseEntity.ok(dto);
    }


    @GetMapping
    public ResponseEntity<Page<PurchaseResponseDTO>> getAllPurchases(Pageable pageable) {
        return ResponseEntity.ok(purchaseService.getAllPurchases(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PurchaseResponseDTO> updatePurchase(@PathVariable Long id,
            @RequestBody PurchaseRequestDTO dto,
    @RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);

        Purchase purchaseEntity = purchaseService.getPurchaseEntityById(id);
        if (purchaseEntity == null) {
            return ResponseEntity.notFound().build();
        }

        Long buyerId = purchaseEntity.getBuyer().getUserId(); // Asegurate que getBuyer() retorna el User
        if (!buyerId.equals(userIdFromToken) && !roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        PurchaseResponseDTO updatedPurchase = purchaseService.updatePurchase(id, dto);
        if (updatedPurchase != null) {
            return ResponseEntity.ok(updatedPurchase);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePurchase(@PathVariable Long id,
    @RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);

        Purchase purchaseEntity = purchaseService.getPurchaseEntityById(id);
        if (purchaseEntity == null) {
            return ResponseEntity.notFound().build();
        }

        Long buyerId = purchaseEntity.getBuyer().getUserId(); // Asegurate que getBuyer() retorna el User
        if (!buyerId.equals(userIdFromToken) && !roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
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
