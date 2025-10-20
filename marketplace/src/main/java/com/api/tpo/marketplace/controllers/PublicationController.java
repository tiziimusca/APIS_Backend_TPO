package com.api.tpo.marketplace.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.api.tpo.marketplace.controllers.config.JwtService;
import com.api.tpo.marketplace.entity.Publication;
import com.api.tpo.marketplace.entity.dto.PublicationRequestDTO;
import com.api.tpo.marketplace.entity.dto.PublicationResponseDTO;
import com.api.tpo.marketplace.service.Interfaces.CommentService;
import com.api.tpo.marketplace.service.Interfaces.FavouriteService;
import com.api.tpo.marketplace.service.Interfaces.InventoryService;
import com.api.tpo.marketplace.service.Interfaces.PublicationService;

@RestController
@RequestMapping("/publications")
public class PublicationController {

    @Autowired
    private PublicationService publicationService;

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private FavouriteService favouriteService;

    @Autowired
    private CommentService commentService;

    @Autowired
    private JwtService jwtService;

    @PostMapping
    public ResponseEntity<PublicationResponseDTO> createPublication(@RequestBody PublicationRequestDTO dto,
            @RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        String roleFromToken = jwtService.extractUserRole(jwt);

        if (!roleFromToken.equals("USER") && !roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        PublicationResponseDTO created = publicationService.createPublication(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PublicationResponseDTO> getPublicationById(@PathVariable Long id) {

        Publication publication = publicationService.getPublicationEntityById(id);
        if (publication == null || publication.getProduct() == null) {
            return ResponseEntity.notFound().build();
        }

        Long productId = publication.getProduct().getProductId();

        PublicationResponseDTO dto = publicationService.getPublicationById(id);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<Page<PublicationResponseDTO>> getAllPublications(Pageable pageable) {
        return ResponseEntity.ok(publicationService.getAllPublications(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PublicationResponseDTO> updatePublication(@PathVariable Long id,
            @RequestBody PublicationRequestDTO dto,
            @RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);

        Publication publication = publicationService.getPublicationEntityById(id);
        if (publication == null || publication.getProduct() == null) {
            return ResponseEntity.notFound().build();
        }

        Long productId = publication.getProduct().getProductId();
        boolean isOwner = inventoryService.userOwnsProduct(productId, userIdFromToken);
        if (!isOwner && !roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        PublicationResponseDTO updated = publicationService.updatePublication(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePublication(@PathVariable Long id,
            @RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);

        Publication publication = publicationService.getPublicationEntityById(id);
        if (publication == null || publication.getProduct() == null) {
            return ResponseEntity.notFound().build();
        }

        Long productId = publication.getProduct().getProductId();
        boolean isOwner = inventoryService.userOwnsProduct(productId, userIdFromToken);
        if (!isOwner && !roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        
        favouriteService.deleteFavouritesByPublicationId(id);

        commentService.deleteCommentsByPublicationId(id);

        publicationService.deletePublication(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/active")
    public ResponseEntity<List<PublicationResponseDTO>> getActivePublications() {
        return ResponseEntity.ok(publicationService.getActivePublications());
    }

    @GetMapping("/type/{publicationType}")
    public ResponseEntity<List<PublicationResponseDTO>> findByPublicationType(@PathVariable String publicationType) {
        return ResponseEntity.ok(publicationService.findByPublicationType(publicationType));
    }

    @GetMapping("/price-range")
    public ResponseEntity<List<PublicationResponseDTO>> getPublicationsByPriceRange(
            @RequestParam Double minPrice,
            @RequestParam Double maxPrice) {
        return ResponseEntity.ok(publicationService.getPublicationsByPriceRange(minPrice, maxPrice));
    }

    @GetMapping("/search-discount")
    public ResponseEntity<List<PublicationResponseDTO>> getPublicationByDiscount(
            @RequestParam int discount) {
        return ResponseEntity.ok(publicationService.getPublicationByDiscount(discount));
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<List<PublicationResponseDTO>> getPublicationsByProductId(@PathVariable Long productId) {
        return ResponseEntity.ok(publicationService.getPublicationsByProductId(productId));
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<PublicationResponseDTO>> getPublicationsByOwnerId(@PathVariable Long ownerId) {
        return ResponseEntity.ok(publicationService.getPublicationsByOwnerId(ownerId));
    }

    @GetMapping("/filters")
    public ResponseEntity<Page<PublicationResponseDTO>> getFilterPublications(
        @RequestParam(required = false) List<String> publicationType,
        @RequestParam(required = false) Double maxPrice, 
        @RequestParam(required = false) Boolean hasDiscount,
        Pageable pageable) {
    Page<PublicationResponseDTO> pageResult = publicationService.getFilterPublications(publicationType, maxPrice, hasDiscount, pageable);
    return ResponseEntity.ok(pageResult);
}


    
}
