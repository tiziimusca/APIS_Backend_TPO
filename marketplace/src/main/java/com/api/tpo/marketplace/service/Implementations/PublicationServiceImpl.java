package com.api.tpo.marketplace.service.Implementations;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.api.tpo.marketplace.entity.Product;
import com.api.tpo.marketplace.entity.Publication;
import com.api.tpo.marketplace.entity.dto.PublicationRequestDTO;
import com.api.tpo.marketplace.entity.dto.PublicationResponseDTO;
import com.api.tpo.marketplace.exceptions.ResourceNotFoundException;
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
        publication.setState(dto.isState());
        publication.setPublicationDate(dto.getPublicationDate());
        publication.setPublicationType(dto.getPublicationType());
        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + dto.getProductId()));
        publication.setProduct(product);

        if (dto.getPrice() <= 0) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.BAD_REQUEST,
                    "Price must be positive.");
        }
        if (dto.getDiscount() < 0) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.BAD_REQUEST,
                    "Discount must be non-negative.");
        }
        if (dto.getPublicationDate() != null && dto.getPublicationDate().isAfter(java.time.LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Publication date cannot be in the future.");
        }
        Publication saved = publicationRepository.save(publication);
        return mapToResponse(saved);
    }

    @Override
    public PublicationResponseDTO getPublicationById(Long id) {
        return publicationRepository.findById(id)
                .map(this::mapToResponse)
                .orElse(null);
    }

    @Override
    public Page<PublicationResponseDTO> getAllPublications(Pageable pageable) {
        return publicationRepository.findAll(pageable).map(this::mapToResponse);
    }

    @Override
    public PublicationResponseDTO updatePublication(Long id, PublicationRequestDTO dto) {
        return publicationRepository.findById(id).map(existing -> {
            existing.setPrice(dto.getPrice());
            existing.setDiscount(dto.getDiscount());
            System.out.println(dto.isState());
            existing.setState(dto.isState());
            System.out.println(existing.isState());
            existing.setPublicationDate(dto.getPublicationDate());
            existing.setPublicationType(dto.getPublicationType());
            if (dto.getPrice() <= 0) {
                throw new org.springframework.web.server.ResponseStatusException(
                        org.springframework.http.HttpStatus.BAD_REQUEST,
                        "Price must be positive.");
            }
            if (dto.getDiscount() < 0) {
                throw new org.springframework.web.server.ResponseStatusException(
                        org.springframework.http.HttpStatus.BAD_REQUEST,
                        "Discount must be non-negative.");
            }
            if (dto.getPublicationDate() != null && dto.getPublicationDate().isAfter(java.time.LocalDate.now())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Publication date cannot be in the future.");
            }
            if (dto.getProductId() != null) {
                Product product = productRepository.findById(dto.getProductId()).orElseThrow(
                        () -> new ResourceNotFoundException("Product not found with id " + dto.getProductId()));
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
        dto.setState(publication.isState());
        if (publication.getProduct() != null) {
            dto.setProductName(publication.getProduct().getProductName());
            dto.setAuthorName(publication.getProduct().getAuthor().getName() + " "
                    + publication.getProduct().getAuthor().getSurname());
        }
        dto.setPrice(publication.getPrice());
        dto.setDiscount(publication.getDiscount());
        dto.setPublicationDate(publication.getPublicationDate());
        dto.setPublicationType(publication.getPublicationType());
        if (publication.getProduct() != null && publication.getProduct().getImages() != null
                && !publication.getProduct().getImages().isEmpty()) {
            dto.setProductPicture(publication.getProduct().getImages().get(0).getImageUrl());
        } else {
            dto.setProductPicture(null);
        }

        return dto;
    }

    @Override
    public List<PublicationResponseDTO> getActivePublications() {
        return publicationRepository.findByStateTrue().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<PublicationResponseDTO> findByPublicationType(String publicationType) {
        return publicationRepository.findByPublicationType(publicationType).stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<PublicationResponseDTO> getPublicationsByPriceRange(Double minPrice, Double maxPrice) {
        return publicationRepository.findByPriceBetween(minPrice, maxPrice).stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<PublicationResponseDTO> getPublicationByDiscount(int discount) {
        return publicationRepository.findByDiscount(discount).stream()
                .map(this::mapToResponse)
                .toList();
    }

    // @Override
    // public Long getOwnerIdByPublication(Long publicationId) {
    // return publicationRepository.findOwnerIdByPublicationId(publicationId);
    // }

    @Override
    public List<PublicationResponseDTO> getPublicationsByProductId(Long productId) {
        return publicationRepository.findByProductProductId(productId).stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<PublicationResponseDTO> getPublicationsByOwnerId(Long ownerId) {
        return publicationRepository.findByUserIdFromInventory(ownerId).stream()
                .map(this::mapToResponse)
                .toList();
    }

    public Publication getPublicationEntityById(Long id) {
        return publicationRepository.findById(id).orElse(null);
    }

    @Override
    public Page<PublicationResponseDTO> getFilterPublications(List<String> publicationType, Double maxPrice,
            Boolean hasDiscount, Pageable pageable) {
        Page<Publication> publicationPage = publicationRepository.findByFilters(publicationType, maxPrice, hasDiscount,
                pageable);
        return publicationPage.map(this::mapToResponse);
    }

}
