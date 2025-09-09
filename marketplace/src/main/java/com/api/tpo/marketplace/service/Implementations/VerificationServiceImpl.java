package com.api.tpo.marketplace.service.Implementations;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.api.tpo.marketplace.entity.Product;
import com.api.tpo.marketplace.entity.User;
import com.api.tpo.marketplace.entity.Verification;
import com.api.tpo.marketplace.entity.dto.VerificationRequestDTO;
import com.api.tpo.marketplace.entity.dto.VerificationResponseDTO;
import com.api.tpo.marketplace.exceptions.ResourceNotFoundException;
import com.api.tpo.marketplace.repository.ProductRepository;
import com.api.tpo.marketplace.repository.UserRepository;
import com.api.tpo.marketplace.repository.VerificationRepository;
import com.api.tpo.marketplace.service.Interfaces.VerificationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VerificationServiceImpl implements VerificationService {

    private final VerificationRepository verificationRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @Override
    public VerificationResponseDTO createVerification(VerificationRequestDTO dto) {
        Verification verification = new Verification();

        User critic = userRepository.findById(dto.getCriticId())
                .orElseThrow(() -> new ResourceNotFoundException("Critic not found with id " + dto.getCriticId()));

        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + dto.getProductId()));

        if (dto.getVerificationDate() != null && dto.getVerificationDate().isAfter(java.time.LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Verification date cannot be in the future.");
        }

        verification.setCritic(critic);
        verification.setProduct(product);
        verification.setStatus(dto.getStatus());
        verification.setVerificationDate(dto.getVerificationDate());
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
        Verification verification = verificationRepository.findById(id).orElse(null);
        return verification != null ? mapToResponse(verification) : null;
    }

    @Override
    public Page<VerificationResponseDTO> getAllVerifications(Pageable pageable) {
        return verificationRepository.findAll(pageable).map(this::mapToResponse);
    }

    @Override
    public VerificationResponseDTO updateVerification(Long id, VerificationRequestDTO dto) {

        if (dto.getVerificationDate() != null && dto.getVerificationDate().isAfter(java.time.LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Verification date cannot be in the future.");
        }

        return verificationRepository.findById(id).map(existingVerification -> {
            User critic = userRepository.findById(dto.getCriticId())
                    .orElseThrow(() -> new ResourceNotFoundException("Critic not found with id " + dto.getCriticId()));
            existingVerification.setCritic(critic);
            Product product = productRepository.findById(dto.getProductId())
                    .orElseThrow(
                            () -> new ResourceNotFoundException("Product not found with id " + dto.getProductId()));
            existingVerification.setProduct(product);
            existingVerification.setStatus(dto.getStatus());
            existingVerification.setVerificationDate(dto.getVerificationDate());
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
