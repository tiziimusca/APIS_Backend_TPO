package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.api.tpo.marketplace.entity.Publication;
import com.api.tpo.marketplace.entity.dto.PublicationRequestDTO;
import com.api.tpo.marketplace.entity.dto.PublicationResponseDTO;

public interface PublicationService {
    PublicationResponseDTO createPublication(PublicationRequestDTO dto);

    PublicationResponseDTO getPublicationById(Long id);

    Page<PublicationResponseDTO> getAllPublications(Pageable pageable);

    PublicationResponseDTO updatePublication(Long id, PublicationRequestDTO dto);

    void deletePublication(Long id);

    List<PublicationResponseDTO> getActivePublications();

    List<PublicationResponseDTO> findByPublicationType(String publicationType);

    List<PublicationResponseDTO> getPublicationsByPriceRange(Double minPrice, Double maxPrice);

    List<PublicationResponseDTO> getPublicationByDiscount(int discount);

    List<PublicationResponseDTO> getPublicationsByProductId(Long productId);

    List<PublicationResponseDTO> getPublicationsByOwnerId(Long ownerId);

    Publication getPublicationEntityById(Long id);

    Page<PublicationResponseDTO> getFilterPublications(List<String> publicationType, Double maxPrice, Boolean hasDiscount, Pageable pageable);
}
