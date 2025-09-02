package com.api.tpo.marketplace.service.Implementations;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.tpo.marketplace.entity.Publication;
import com.api.tpo.marketplace.entity.User;
import com.api.tpo.marketplace.entity.Favourite;
import com.api.tpo.marketplace.entity.Inventory;
import com.api.tpo.marketplace.entity.Product;
import com.api.tpo.marketplace.entity.dto.FavouriteResponseDTO;
import com.api.tpo.marketplace.entity.dto.PublicationRequestDTO;
import com.api.tpo.marketplace.entity.dto.PublicationResponseDTO;
import com.api.tpo.marketplace.repository.ProductRepository;
import com.api.tpo.marketplace.repository.PublicationRepository;
import com.api.tpo.marketplace.service.Interfaces.PublicationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PublicationServiceImpl implements PublicationService {

    private final PublicationRepository publicationRepository;
    private final ProductRepository productRepository;


    @Override
    public PublicationResponseDTO createPublication(PublicationRequestDTO dto) {
        Publication publication = new Publication();
        publication.setPrice(dto.getPrice());
        publication.setDiscount(dto.getDiscount()); 
        publication.setState(dto.getState());
        publication.setPublicationDate(dto.getPublicationDate());
        publication.setPublicationType(dto.getPublicationType());
        Product product = productRepository.findById(dto.getProductId())
        .orElseThrow(() -> new RuntimeException("Product not found"));
        publication.setProduct(product);

        Publication saved =  publicationRepository.save(publication);
        return mapToResponse(saved);
    }

    @Override
    public PublicationResponseDTO getPublicationById(Long id) {
        return publicationRepository.findById(id)
                .map(this::mapToResponse)
                .orElse(null);
    }

    @Override
    public List<PublicationResponseDTO> getAllPublications() {
        return publicationRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public PublicationResponseDTO updatePublication(Long id, PublicationRequestDTO dto) {
        return publicationRepository.findById(id).map(existing -> {
            existing.setPrice(dto.getPrice());
            existing.setDiscount(dto.getDiscount());
            existing.setState(dto.getState());
            existing.setPublicationDate(dto.getPublicationDate());
            existing.setPublicationType(dto.getPublicationType());

            if (dto.getProductId() != null) {
                Product product = productRepository.findById(dto.getProductId()).orElse(null);
                existing.setProduct(product);
            }

            Publication updated = publicationRepository.save(existing);
            return mapToResponse(updated);
        }).orElse(null);
    }

    @Override
    public void deletePublication(Long id) {
        if (publicationRepository.existsById(id)) {
            publicationRepository.deleteById(id);
        }
    }

    private PublicationResponseDTO mapToResponse(Publication publication) {
    PublicationResponseDTO dto = new PublicationResponseDTO();

    dto.setPublicationId(publication.getPublicationId());

    if (publication.getProduct() != null) {
        dto.setProductName(publication.getProduct().getProductName());
    }
    dto.setPrice(publication.getPrice());
    dto.setDiscount(publication.getDiscount());
    dto.setPublicationDate(publication.getPublicationDate());
    dto.setPublicationType(publication.getPublicationType());

    return dto;
}
}
