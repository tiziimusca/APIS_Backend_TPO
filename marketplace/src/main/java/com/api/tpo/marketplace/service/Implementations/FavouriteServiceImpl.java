package com.api.tpo.marketplace.service.Implementations;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.tpo.marketplace.entity.Favourite;
import com.api.tpo.marketplace.repository.FavouriteRepository;
import com.api.tpo.marketplace.service.Interfaces.FavouriteService;

@Service
public class FavouriteServiceImpl implements FavouriteService {

    @Autowired
    private FavouriteRepository favouriteRepository;

    @Override
    public Favourite createFavourite(Favourite favourite) {
        return favouriteRepository.save(favourite);
    }

    @Override
    public Favourite getFavouriteById(Long id) {
        return favouriteRepository.findById(id).orElse(null);
    }

    @Override
    public List<Favourite> getAllFavourites() {
        return favouriteRepository.findAll();
    }

    @Override
    public Favourite updateFavourite(Long id, Favourite favourite) {
        if (favouriteRepository.existsById(id)) {
            favourite.setFavouriteId(id);
            return favouriteRepository.save(favourite);
        }
        return null;
    }

    @Override
    public void deleteFavourite(Long id) {
        if (favouriteRepository.existsById(id)) {
            favouriteRepository.deleteById(id);
        }
    }

}
