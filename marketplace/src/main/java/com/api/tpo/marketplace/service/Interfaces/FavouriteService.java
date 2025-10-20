package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.api.tpo.marketplace.entity.Favourite;
import com.api.tpo.marketplace.entity.dto.FavouriteRequestDTO;
import com.api.tpo.marketplace.entity.dto.FavouriteResponseDTO;

public interface FavouriteService {
    FavouriteResponseDTO createFavourite(FavouriteRequestDTO favourite);

    FavouriteResponseDTO getFavouriteById(Long id);

    Page<FavouriteResponseDTO> getAllFavourites(Pageable pageable);

    void deleteFavourite(Long id);

    List<FavouriteResponseDTO> getFavouritesByUserId(Long userId);

    Favourite getFavouriteEntityById(Long id);

    void deleteFavouritesByPublicationId(Long publicationId);
}
