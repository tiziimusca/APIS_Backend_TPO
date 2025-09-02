package com.api.tpo.marketplace.service.Implementations;

import java.util.List;

import org.springframework.stereotype.Service;

import com.api.tpo.marketplace.entity.PurchaseDetail;
import com.api.tpo.marketplace.entity.dto.PurchaseDetailRequestDTO;
import com.api.tpo.marketplace.entity.dto.PurchaseDetailResponseDTO;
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
        purchaseDetail.setPurchase(purchaseRepository.findById(dto.getPurchaseId()).orElse(null));
        purchaseDetail.setPublication(publicationRepository.findById(dto.getPublicationId()).orElse(null));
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
    public List<PurchaseDetailResponseDTO> getAllPurchaseDetails() {
        return purchaseDetailsRepository.findAll().stream()
                .map(this::MapToResponse)
                .toList();
    }

    @Override
    public PurchaseDetailResponseDTO updatePurchaseDetail(Long id, PurchaseDetailRequestDTO dto) {
        return purchaseDetailsRepository.findById(id).map(existingDetail -> {
            existingDetail.setPurchase(purchaseRepository.findById(dto.getPurchaseId()).orElse(null));
            existingDetail.setPublication(publicationRepository.findById(dto.getPublicationId()).orElse(null));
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
        return dto;
    }
}