package com.api.tpo.marketplace.service.Implementations;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.api.tpo.marketplace.entity.PurchaseDetail;
import com.api.tpo.marketplace.entity.dto.PurchaseDetailRequestDTO;
import com.api.tpo.marketplace.entity.dto.PurchaseDetailResponseDTO;
import com.api.tpo.marketplace.exceptions.ResourceNotFoundException;
import com.api.tpo.marketplace.repository.PublicationRepository;
import com.api.tpo.marketplace.repository.PurchaseDetailsRepository;
import com.api.tpo.marketplace.repository.PurchaseRepository;
import com.api.tpo.marketplace.service.Interfaces.PurchaseDetailsService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PurchaseDetailsServiceImpl implements PurchaseDetailsService {

    private final PurchaseDetailsRepository purchaseDetailsRepository;
    private final PurchaseRepository purchaseRepository;
    private final PublicationRepository publicationRepository;

    @Override
    public PurchaseDetailResponseDTO createPurchaseDetail(PurchaseDetailRequestDTO dto) {
        PurchaseDetail purchaseDetail = new PurchaseDetail();
        purchaseDetail.setPurchase(purchaseRepository.findById(dto.getPurchaseId())
                .orElseThrow(() -> new ResourceNotFoundException("Purchase not found with id " + dto.getPurchaseId())));
        purchaseDetail.setPublication(publicationRepository.findById(dto.getPublicationId()).orElseThrow(
                () -> new ResourceNotFoundException("Publication not found with id " + dto.getPublicationId())));
        if (dto.getAmount() <= 0) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.BAD_REQUEST,
                    "Total amount must be positive.");
        }
        if (dto.getUnitPrice() <= 0) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.BAD_REQUEST,
                    "Unit price must be positive.");
        }
        purchaseDetail.setAmount(dto.getAmount());
        purchaseDetail.setUnitPrice(dto.getUnitPrice());
        PurchaseDetail saved = purchaseDetailsRepository.save(purchaseDetail);
        return MapToResponse(saved);
    }

    @Override
    public PurchaseDetailResponseDTO getPurchaseDetailById(Long id) {
        PurchaseDetail purchaseDetail = purchaseDetailsRepository.findById(id).orElse(null);
        return MapToResponse(purchaseDetail);
    }

    @Override
    public Page<PurchaseDetailResponseDTO> getAllPurchaseDetails(Pageable pageable) {
        return purchaseDetailsRepository.findAll(pageable).map(this::MapToResponse);
    }

    @Override
    public PurchaseDetailResponseDTO updatePurchaseDetail(Long id, PurchaseDetailRequestDTO dto) {
        return purchaseDetailsRepository.findById(id).map(existingDetail -> {
            if (dto.getAmount() <= 0) {
                throw new org.springframework.web.server.ResponseStatusException(
                        org.springframework.http.HttpStatus.BAD_REQUEST,
                        "Total amount must be positive.");
            }
            if (dto.getUnitPrice() <= 0) {
                throw new org.springframework.web.server.ResponseStatusException(
                        org.springframework.http.HttpStatus.BAD_REQUEST,
                        "Unit price must be positive.");
            }
            existingDetail.setPurchase(purchaseRepository.findById(dto.getPurchaseId()).orElseThrow(
                    () -> new ResourceNotFoundException("Purchase not found with id " + dto.getPurchaseId())));
            existingDetail.setPublication(publicationRepository.findById(dto.getPublicationId()).orElseThrow(
                    () -> new ResourceNotFoundException("Publication not found with id " + dto.getPublicationId())));
            existingDetail.setAmount(dto.getAmount());
            existingDetail.setUnitPrice(dto.getUnitPrice());
            PurchaseDetail updated = purchaseDetailsRepository.save(existingDetail);
            return MapToResponse(updated);
        }).orElse(null);
    }

    @Override
    public void deletePurchaseDetail(Long id) {
        if (purchaseDetailsRepository.existsById(id)) {
            purchaseDetailsRepository.deleteById(id);
        }
    }

    private PurchaseDetailResponseDTO MapToResponse(PurchaseDetail purchaseDetail) {
        PurchaseDetailResponseDTO dto = new PurchaseDetailResponseDTO();
        dto.setPurchaseDetailId(purchaseDetail.getPurchaseDetailId());
        dto.setPurchaseId(purchaseDetail.getPurchase().getPurchaseId());
        dto.setPublicationType(purchaseDetail.getPublication().getPublicationType());
        dto.setAmount(purchaseDetail.getAmount());
        dto.setUnitPrice(purchaseDetail.getUnitPrice());
        dto.setTotalPrice(purchaseDetail.getUnitPrice() * purchaseDetail.getAmount());

        dto.setProductName(purchaseDetail.getPublication().getProduct().getProductName());
        dto.setProductDescription(purchaseDetail.getPublication().getProduct().getDescription());
        dto.setPaidWith(purchaseDetail.getPurchase().getPaymentMethod());
        dto.setPurchaseDate(purchaseDetail.getPurchase().getDate());
        return dto;
    }

    public PurchaseDetail getPurchaseDetailEntityById(Long id) {
        return purchaseDetailsRepository.findById(id).orElse(null);
    }

    public Page<PurchaseDetailResponseDTO> getPurchaseDetailsByUserId(Long userId, Pageable pageable) {
        return purchaseDetailsRepository.findByPurchase_Buyer_UserId(userId, pageable)
                .map(this::MapToResponse);
    }
}