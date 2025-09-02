package com.api.tpo.marketplace.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.tpo.marketplace.entity.dto.PublicationRequestDTO;
import com.api.tpo.marketplace.entity.dto.PublicationResponseDTO;
import com.api.tpo.marketplace.service.Interfaces.PublicationService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/publications")
public class PublicationController {
    
    @Autowired
    private PublicationService publicationService;

    @PostMapping("/create")
    public ResponseEntity<PublicationResponseDTO> createPublication(@RequestBody PublicationRequestDTO dto) {
        PublicationResponseDTO created = publicationService.createPublication(dto);
        return ResponseEntity.ok(created); 
    }

    @GetMapping("/{id}")
    public ResponseEntity<PublicationResponseDTO> getPublicationById(@PathVariable Long id) {
        PublicationResponseDTO dto = publicationService.getPublicationById(id);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<PublicationResponseDTO>> getAllPublications() {
        return ResponseEntity.ok(publicationService.getAllPublications());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PublicationResponseDTO> updatePublication(@
    PathVariable Long id, 
    @RequestBody PublicationRequestDTO dto) {
        PublicationResponseDTO updated = publicationService.updatePublication(id, dto);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePublication(@PathVariable Long id) {
            publicationService.deletePublication(id);
        return ResponseEntity.noContent().build();
    }
}
