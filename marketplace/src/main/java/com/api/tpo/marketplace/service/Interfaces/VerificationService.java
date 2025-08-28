package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;


import com.api.tpo.marketplace.entity.dto.VerificationRequestDTO;
import com.api.tpo.marketplace.entity.dto.VerificationResponseDTO;

public interface VerificationService {
    VerificationResponseDTO createVerification(VerificationRequestDTO dto);

    VerificationResponseDTO getVerificationById(Long id);

    List<VerificationResponseDTO> getAllVerifications();

    VerificationResponseDTO updateVerification(Long id, VerificationRequestDTO dto);

    void deleteVerification(Long id);
}
