package com.api.tpo.marketplace.service.Implementations;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.api.tpo.marketplace.entity.Favourite;
import com.api.tpo.marketplace.entity.Publication;
import com.api.tpo.marketplace.entity.User;
import com.api.tpo.marketplace.entity.dto.FavouriteRequestDTO;
import com.api.tpo.marketplace.entity.dto.FavouriteResponseDTO;
import com.api.tpo.marketplace.exceptions.ResourceNotFoundException;
import com.api.tpo.marketplace.repository.FavouriteRepository;
import com.api.tpo.marketplace.repository.ProductRepository;
import com.api.tpo.marketplace.repository.PublicationRepository;
import com.api.tpo.marketplace.repository.UserRepository;
import com.api.tpo.marketplace.service.Interfaces.FavouriteService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FavouriteServiceImpl implements FavouriteService {

    private final FavouriteRepository favouriteRepository;
    private final PublicationRepository publicationRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    @Override
    public FavouriteResponseDTO createFavourite(FavouriteRequestDTO dto) {
        Favourite favourite = new Favourite();
        Publication publication = publicationRepository.findById(dto.getPublicationId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Publication not found with id " + dto.getPublicationId()));
        favourite.setPublication(publication);

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + dto.getUserId()));
        favourite.setUser(user);

        Favourite saved = favouriteRepository.save(favourite);
        return mapToResponse(saved);
    }

    @Override
    public FavouriteResponseDTO getFavouriteById(Long id) {
        return favouriteRepository.findById(id)
                .map(this::mapToResponse)
                .orElse(null);
    }

    @Override
    public Page<FavouriteResponseDTO> getAllFavourites(Pageable pageable) {
        return favouriteRepository.findAll(pageable).map(this::mapToResponse);
    }

    @Override
    public void deleteFavourite(Long id) {
        if (favouriteRepository.existsById(id)) {
            favouriteRepository.deleteById(id);
        }
    }

    private FavouriteResponseDTO mapToResponse(Favourite favourite) {
        FavouriteResponseDTO dto = new FavouriteResponseDTO();
        dto.setFavouriteId(favourite.getFavouriteId());

        if (favourite.getPublication() != null) {
            dto.setPublicationType(favourite.getPublication().getPublicationType());
            dto.setPrice(favourite.getPublication().getPrice());
            dto.setPublicationId(favourite.getPublication().getPublicationId());
            dto.setAuthorName(favourite.getPublication().getProduct().getAuthor().getName() + " "
                    + favourite.getPublication().getProduct().getAuthor().getSurname());
            dto.setProductName(favourite.getPublication().getProduct().getProductName());
            if (favourite.getPublication().getProduct().getImages() != null
                    && !favourite.getPublication().getProduct().getImages().isEmpty()) {
                dto.setPublicationPicture(favourite.getPublication().getProduct().getImages().get(0).getImageUrl());
            } else {
                dto.setPublicationPicture(null);
            }

        }

        if (favourite.getUser() != null) {
            dto.setUserName(favourite.getUser().getName() + " " + favourite.getUser().getSurname());
        }

        return dto;
    }

    public List<FavouriteResponseDTO> getFavouritesByUserId(Long userId) {
        return favouriteRepository.findByUserUserId(userId).stream()
                .map(this::mapToResponse)
                .toList();
    }

    public Favourite getFavouriteEntityById(Long id) {
        return favouriteRepository.findById(id).orElse(null);
    }

    @Transactional
    public void deleteFavouritesByPublicationId(Long publicationId) {
        favouriteRepository.deleteByPublication_PublicationId(publicationId);
    }


}
