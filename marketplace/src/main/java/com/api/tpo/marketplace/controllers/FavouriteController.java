package com.api.tpo.marketplace.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.tpo.marketplace.entity.Favourite;
import com.api.tpo.marketplace.service.Interfaces.FavouriteService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/favourites")
public class FavouriteController {

    @Autowired
    private FavouriteService favouriteService;

    @PostMapping("/create")
    public Favourite createImage(@RequestBody Favourite favourite) {
        return favouriteService.createFavourite(favourite);
    }

    @GetMapping("/{id}")
    public Favourite getFavouriteById(@PathVariable Long id) {
        return favouriteService.getFavouriteById(id);
    }

    @GetMapping
    public List<Favourite> getAllFavourites() {
        return favouriteService.getAllFavourites();
    }

    @PutMapping("/{id}")
    public Favourite updateFavourite(@PathVariable Long id, @RequestBody Favourite favourite) {
        return favouriteService.updateFavourite(id, favourite);
    }

    @DeleteMapping("/{id}")
    public void deleteFavourite (@PathVariable Long id) {
        favouriteService.deleteFavourite(id);
    }

}
