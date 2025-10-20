package com.api.tpo.marketplace.controllers;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.tpo.marketplace.controllers.config.JwtService;
import com.api.tpo.marketplace.entity.Favourite;
import com.api.tpo.marketplace.entity.dto.FavouriteRequestDTO;
import com.api.tpo.marketplace.entity.dto.FavouriteResponseDTO;
import com.api.tpo.marketplace.service.Interfaces.FavouriteService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@RestController
@RequestMapping("/favourites")
public class FavouriteController {

    @Autowired
    private FavouriteService favouriteService;

    @Autowired
    private JwtService jwtService;

    @PostMapping
    public ResponseEntity<FavouriteResponseDTO> createImage(@RequestBody FavouriteRequestDTO dto) {
        FavouriteResponseDTO created = favouriteService.createFavourite(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FavouriteResponseDTO> getFavouriteById(@PathVariable Long id,
    @RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);

        Favourite favourite = favouriteService.getFavouriteEntityById(id);
        if (favourite == null) {
            return ResponseEntity.notFound().build();
        }

        Long ownerId = favourite.getUser().getUserId();
        if (!ownerId.equals(userIdFromToken) && !roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        FavouriteResponseDTO dto = favouriteService.getFavouriteById(id);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<Page<FavouriteResponseDTO>> getAllFavourites(Pageable pageable) {
        return ResponseEntity.ok(favouriteService.getAllFavourites(pageable));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFavourite(@PathVariable Long id,
    @RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);

        Favourite favourite = favouriteService.getFavouriteEntityById(id);
        if (favourite == null) {
            return ResponseEntity.notFound().build();
        }

        Long ownerId = favourite.getUser().getUserId();
        if (!ownerId.equals(userIdFromToken) && !roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }


        favouriteService.deleteFavourite(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<FavouriteResponseDTO>> getFavouritesByUserId(@PathVariable Long userId) {
        List<FavouriteResponseDTO> favourites = favouriteService.getFavouritesByUserId(userId);
        return ResponseEntity.ok(favourites); // siempre devuelve 200 OK, incluso si está vacío
    }

    @DeleteMapping("/publication/{publicationId}")
    public ResponseEntity<Void> deleteFavouritesByPublicationId(@PathVariable Long publicationId) {
        favouriteService.deleteFavouritesByPublicationId(publicationId);
        return ResponseEntity.noContent().build();
    }

}
