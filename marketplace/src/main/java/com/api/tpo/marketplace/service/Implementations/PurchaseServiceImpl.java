package com.api.tpo.marketplace.service.Implementations;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.api.tpo.marketplace.entity.Purchase;
import com.api.tpo.marketplace.entity.PurchaseDetail;
import com.api.tpo.marketplace.entity.User;
import com.api.tpo.marketplace.entity.dto.PurchaseRequestDTO;
import com.api.tpo.marketplace.entity.dto.PurchaseResponseDTO;
import com.api.tpo.marketplace.exceptions.ResourceNotFoundException;
import com.api.tpo.marketplace.repository.PurchaseDetailsRepository;
import com.api.tpo.marketplace.repository.PurchaseRepository;
import com.api.tpo.marketplace.repository.UserRepository;
import com.api.tpo.marketplace.service.Interfaces.PurchaseService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PurchaseServiceImpl implements PurchaseService {

    private final PurchaseRepository purchaseRepository;
    private final PurchaseDetailsRepository purchaseDetailRepository;
    private final UserRepository userRepository;

    @Override
    public PurchaseResponseDTO createPurchase(PurchaseRequestDTO dto) {
        Purchase purchase = new Purchase();
        purchase.setBuyer(userRepository.findById(dto.getBuyerId())
                .orElseThrow(() -> new ResourceNotFoundException("Buyer not found with id " + dto.getBuyerId())));
        purchase.setTotalAmount(dto.getTotalAmount());
        purchase.setPurchaseState(dto.getPurchaseState());
        purchase.setMailingAddress(dto.getMailingAddress());
        purchase.setDate(dto.getDate());
        purchase.setPaymentMethod(dto.getPaymentMethod());

        if (dto.getDate() != null && dto.getDate().isAfter(java.time.LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "The date cannot be in the future.");
        }

        if (dto.getTotalAmount() <= 0) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.BAD_REQUEST,
                    "Total amount must be positive.");
        }

        if (dto.getPurchaseDetailIds() != null && !dto.getPurchaseDetailIds().isEmpty()) {
            List<PurchaseDetail> purchaseDetails = purchaseDetailRepository.findAllById(dto.getPurchaseDetailIds());
            purchase.setPurchaseDetails(purchaseDetails);
        }

        Purchase saved = purchaseRepository.save(purchase);
        return mapToResponse(saved);
    }

    @Override
    public PurchaseResponseDTO getPurchaseById(Long id) {
        Purchase purchase = purchaseRepository.findById(id).orElse(null);
        return purchase != null ? mapToResponse(purchase) : null;
    }

    @Override
    public Page<PurchaseResponseDTO> getAllPurchases(Pageable pageable) {
        return purchaseRepository.findAll(pageable).map(this::mapToResponse);
    }

    @Override
    public PurchaseResponseDTO updatePurchase(Long id, PurchaseRequestDTO purchase) {
        return purchaseRepository.findById(id).map(existingPurchase -> {
            existingPurchase.setBuyer(userRepository.findById(purchase.getBuyerId())
                    .orElseThrow(
                            () -> new ResourceNotFoundException("Buyer not found with id " + purchase.getBuyerId())));
            existingPurchase.setTotalAmount(purchase.getTotalAmount());
            existingPurchase.setPurchaseState(purchase.getPurchaseState());
            existingPurchase.setMailingAddress(purchase.getMailingAddress());
            existingPurchase.setDate(purchase.getDate());
            existingPurchase.setPaymentMethod(purchase.getPaymentMethod());
            if (purchase.getDate() != null && purchase.getDate().isAfter(java.time.LocalDate.now())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "The date cannot be in the future.");
            }
            if (purchase.getTotalAmount() <= 0) {
                throw new org.springframework.web.server.ResponseStatusException(
                        org.springframework.http.HttpStatus.BAD_REQUEST,
                        "Total amount must be positive.");
            }
            if (purchase.getPurchaseDetailIds() != null) {
                List<PurchaseDetail> purchaseDetails = purchaseDetailRepository
                        .findAllById(purchase.getPurchaseDetailIds());
                existingPurchase.setPurchaseDetails(purchaseDetails);
            } else {
                existingPurchase.setPurchaseDetails(null);
            }
            Purchase updated = purchaseRepository.save(existingPurchase);
            return mapToResponse(updated);
        }).orElse(null);
    }

    @Override
    public void deletePurchase(Long id) {
        if (purchaseRepository.existsById(id)) {
            purchaseRepository.deleteById(id);
        }
    }

    private PurchaseResponseDTO mapToResponse(Purchase purchase) {
        PurchaseResponseDTO dto = new PurchaseResponseDTO();
        dto.setPurchaseId(purchase.getPurchaseId());
        User buyer = purchase.getBuyer();
        dto.setBuyerName(buyer != null ? buyer.getName() : null);
        dto.setTotalAmount(purchase.getTotalAmount());
        dto.setPurchaseState(purchase.getPurchaseState());
        dto.setMailingAddress(purchase.getMailingAddress());
        dto.setDate(purchase.getDate());
        dto.setPaymentMethod(purchase.getPaymentMethod());

        return dto;
    }

    public List<PurchaseResponseDTO> getPurchasesByUserId(Long userId) {
        return purchaseRepository.findByBuyerUserId(userId).stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<PurchaseResponseDTO> getPurchasesByState(String state) {
        return purchaseRepository.findByPurchaseState(state).stream()
                .map(this::mapToResponse)
                .toList();
    }

    
    public Purchase getPurchaseEntityById(Long id) {
        return purchaseRepository.findById(id).orElse(null);
    }

}
