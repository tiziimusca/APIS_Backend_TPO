package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import com.api.tpo.marketplace.entity.Favourite;

public interface FavouriteService {
    Favourite createFavourite(Favourite favourite);

    Favourite getFavouriteById(Long id);

    List<Favourite> getAllFavourites();

    Favourite updateFavourite(Long id, Favourite favourite);

    void deleteFavourite(Long id);
}
