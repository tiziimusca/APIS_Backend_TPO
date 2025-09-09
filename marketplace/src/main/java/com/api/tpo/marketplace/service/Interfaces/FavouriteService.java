package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import com.api.tpo.marketplace.entity.dto.FavouriteRequestDTO;
import com.api.tpo.marketplace.entity.dto.FavouriteResponseDTO;

public interface FavouriteService {
    FavouriteResponseDTO createFavourite(FavouriteRequestDTO favourite);

    FavouriteResponseDTO getFavouriteById(Long id);

    List<FavouriteResponseDTO> getAllFavourites();

    void deleteFavourite(Long id);

    List<FavouriteResponseDTO> getFavouritesByUserId(Long userId);
}
