package com.api.tpo.marketplace.controllers;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.tpo.marketplace.entity.Image;
import com.api.tpo.marketplace.entity.Product;
import com.api.tpo.marketplace.entity.dto.ImageRequestDTO;
import com.api.tpo.marketplace.entity.dto.ImageResponseDTO;
import com.api.tpo.marketplace.service.Interfaces.ImageService;
import com.api.tpo.marketplace.service.Interfaces.ProductService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/images")
public class ImageController {

    @Autowired
    private ImageService imageService;
    @Autowired
    private ProductService productService;

    @PostMapping
    public ResponseEntity<ImageResponseDTO> createImage(@RequestBody ImageRequestDTO dto) {
        Product product = productService.getProductEntityById(dto.getProductId());
        if (product == null) {
            return ResponseEntity.badRequest().build();
        }
        Image image = new Image();
        image.setImageUrl(dto.getImageUrl());
        image.setProduct(product);
        Image created = imageService.createImage(image);
        return ResponseEntity.ok(toResponseDTO(created));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ImageResponseDTO> getImageById(@PathVariable Long id) {
        Image image = imageService.getImageById(id);
        if (image == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(toResponseDTO(image));
    }

    @GetMapping
    public ResponseEntity<List<ImageResponseDTO>> getAllImages() {
        List<Image> images = imageService.getAllImages();
        List<ImageResponseDTO> dtos = images.stream().map(this::toResponseDTO).collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ImageResponseDTO> updateImage(@PathVariable Long id, @RequestBody ImageRequestDTO dto) {
        Product product = productService.getProductEntityById(dto.getProductId());
        if (product == null) {
            return ResponseEntity.badRequest().build();
        }
        Image image = new Image();
        image.setImageUrl(dto.getImageUrl());
        image.setProduct(product);
        Image updated = imageService.updateImage(id, image);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(toResponseDTO(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteImage(@PathVariable Long id) {
        imageService.deleteImage(id);
        return ResponseEntity.noContent().build();
    }

    private ImageResponseDTO toResponseDTO(Image image) {
        return new ImageResponseDTO(
            image.getImageId(),
            image.getImageUrl(),
            image.getProduct() != null ? image.getProduct().getProductName() : null
        );
    }
}
