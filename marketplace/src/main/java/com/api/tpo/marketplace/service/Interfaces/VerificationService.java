package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.api.tpo.marketplace.entity.dto.VerificationRequestDTO;
import com.api.tpo.marketplace.entity.dto.VerificationResponseDTO;

public interface VerificationService {
    VerificationResponseDTO createVerification(VerificationRequestDTO dto);

    VerificationResponseDTO getVerificationById(Long id);

    Page<VerificationResponseDTO> getAllVerifications(Pageable pageable);

    VerificationResponseDTO updateVerification(Long id, VerificationRequestDTO dto);

    void deleteVerification(Long id);
}
