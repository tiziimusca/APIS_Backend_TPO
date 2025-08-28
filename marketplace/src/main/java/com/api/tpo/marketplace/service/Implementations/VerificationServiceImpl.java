package com.api.tpo.marketplace.service.Implementations;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.tpo.marketplace.entity.Product;
import com.api.tpo.marketplace.entity.User;
import com.api.tpo.marketplace.entity.Verification;
import com.api.tpo.marketplace.entity.dto.VerificationRequestDTO;
import com.api.tpo.marketplace.entity.dto.VerificationResponseDTO;
import com.api.tpo.marketplace.repository.ProductRepository;
import com.api.tpo.marketplace.repository.UserRepository;
import com.api.tpo.marketplace.repository.VerificationRepository;
import com.api.tpo.marketplace.service.Interfaces.VerificationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VerificationServiceImpl implements VerificationService {

    @Autowired
    private final VerificationRepository verificationRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    

    @Override
    public VerificationResponseDTO createVerification(VerificationRequestDTO dto) {
        Verification verification = new Verification();
        User critic = userRepository.findById(dto.getCriticId()).orElse(null);
        verification.setCritic(critic);
        Product product = productRepository.findById(dto.getProductId()).orElse(null);
        verification.setProduct(product);
        verification.setStatus(dto.getStatus());
        verification.setVerificationDate((Date) dto.getVerificationDate());
        verification.setDescription(dto.getDescription());
        Verification saved = verificationRepository.save(verification);
        return mapToResponse(saved);
    }

    private VerificationResponseDTO mapToResponse(Verification verification) {
        VerificationResponseDTO dto = new VerificationResponseDTO();
        dto.setVerificationId(verification.getVerificationId());
        dto.setProductId(verification.getProduct() != null ? verification.getProduct().getProductId() : null);
        dto.setProductName(verification.getProduct() != null ? verification.getProduct().getProductName() : null);
        dto.setCriticId(verification.getCritic() != null ? verification.getCritic().getUserId() : null);
        dto.setCriticName(verification.getCritic() != null ? verification.getCritic().getName() : null);
        dto.setStatus(verification.getStatus());
        dto.setVerificationDate(verification.getVerificationDate());
        dto.setDescription(verification.getDescription());
        return dto;
    }

    @Override
    public VerificationResponseDTO getVerificationById(Long id) {
        Verification verification=  verificationRepository.findById(id).orElse(null);
        return verification != null ? mapToResponse(verification) : null;
    }

    @Override
    public List<VerificationResponseDTO> getAllVerifications() {
        return verificationRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public VerificationResponseDTO updateVerification(Long id, VerificationRequestDTO dto) {
        return verificationRepository.findById(id).map(existingVerification -> {
        User critic = userRepository.findById(dto.getCriticId()).orElse(null);
        existingVerification.setCritic(critic);
        Product product = productRepository.findById(dto.getProductId()).orElse(null);
        existingVerification.setProduct(product);
        existingVerification.setStatus(dto.getStatus());
        existingVerification.setVerificationDate((Date) dto.getVerificationDate());
        existingVerification.setDescription(dto.getDescription());
        Verification updated = verificationRepository.save(existingVerification);
        return mapToResponse(updated);
        }).orElse(null);
    }

    @Override
    public void deleteVerification(Long id) {
        if (verificationRepository.existsById(id)) {
            verificationRepository.deleteById(id);
        }
    }

}
