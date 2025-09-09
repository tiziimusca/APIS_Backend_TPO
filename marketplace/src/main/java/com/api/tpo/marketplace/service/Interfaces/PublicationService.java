package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import com.api.tpo.marketplace.entity.dto.PublicationRequestDTO;
import com.api.tpo.marketplace.entity.dto.PublicationResponseDTO;

public interface PublicationService {
    PublicationResponseDTO createPublication(PublicationRequestDTO dto);

    PublicationResponseDTO getPublicationById(Long id);

    List<PublicationResponseDTO> getAllPublications();

    PublicationResponseDTO updatePublication(Long id, PublicationRequestDTO dto);

    void deletePublication(Long id);

    List<PublicationResponseDTO> getActivePublications();

    List<PublicationResponseDTO> findByPublicationType(String publicationType);

    List<PublicationResponseDTO> getPublicationsByPriceRange(Double minPrice, Double maxPrice);

    List<PublicationResponseDTO> getPublicationByDiscount(int discount);

    // Long getOwnerIdByPublication(Long publicationId);

    List<PublicationResponseDTO> getPublicationsByProductId(Long productId);

    List<PublicationResponseDTO> getPublicationsByOwnerId(Long ownerId);
}
