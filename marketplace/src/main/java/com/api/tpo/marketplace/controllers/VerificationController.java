package com.api.tpo.marketplace.controllers;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.tpo.marketplace.entity.dto.VerificationRequestDTO;
import com.api.tpo.marketplace.entity.dto.VerificationResponseDTO;
import com.api.tpo.marketplace.service.Interfaces.VerificationService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/verifications")
@RequiredArgsConstructor
public class VerificationController {

    @Autowired
    private final VerificationService verificationService;

    @PostMapping
    public ResponseEntity<VerificationResponseDTO> createVerification(@RequestBody VerificationRequestDTO dto) {
        VerificationResponseDTO verification = verificationService.createVerification(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(verification);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VerificationResponseDTO> getVerificationById(@PathVariable Long id) {
        VerificationResponseDTO dto = verificationService.getVerificationById(id);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<Page<VerificationResponseDTO>> getAllVerifications(Pageable pageable) {
        return ResponseEntity.ok(verificationService.getAllVerifications(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VerificationResponseDTO> updateVerification(@PathVariable Long id,
            @RequestBody VerificationRequestDTO verification) {
        VerificationResponseDTO updated = verificationService.updateVerification(id, verification);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVerification(@PathVariable Long id) {
        verificationService.deleteVerification(id);
        return ResponseEntity.noContent().build();
    }

}
