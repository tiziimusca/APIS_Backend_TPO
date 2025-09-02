package com.api.tpo.marketplace.service.Implementations;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.api.tpo.marketplace.entity.Author;
import com.api.tpo.marketplace.entity.Image;
import com.api.tpo.marketplace.entity.Product;
import com.api.tpo.marketplace.entity.dto.AuthorResponseDTO;
import com.api.tpo.marketplace.entity.dto.ImageRequestDTO;
import com.api.tpo.marketplace.entity.dto.ImageResponseDTO;
import com.api.tpo.marketplace.exceptions.ResourceNotFoundException;
import com.api.tpo.marketplace.repository.ImageRepository;
import com.api.tpo.marketplace.repository.ProductRepository;
import com.api.tpo.marketplace.service.Interfaces.ImageService;
import com.api.tpo.marketplace.service.Interfaces.ProductService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ImageServiceImpl implements ImageService {

    private final ImageRepository imageRepository;
    private final ProductRepository productRepository;

    @Override
    public ImageResponseDTO createImage(ImageRequestDTO dto) {
        Image image = new Image();
        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + dto.getProductId()));
        image.setImageUrl(dto.getImageUrl());
        image.setProduct(product);

        Image saved = imageRepository.save(image);

        return mapToResponse(saved);
    }

    @Override
    public ImageResponseDTO getImageById(Long id) {
        Image image = imageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Image not found with id " + id));
        return mapToResponse(image);
    }

    @Override
    public List<ImageResponseDTO> getAllImages() {
        return imageRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ImageResponseDTO updateImage(Long id, ImageRequestDTO image) {
        Image existingImage = imageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Image not found with id " + id));

        existingImage.setImageUrl(image.getImageUrl());
        existingImage.setProduct(productRepository.findById(image.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + image.getProductId())));

        Image updatedImage = imageRepository.save(existingImage);
        return mapToResponse(updatedImage);
    }

    @Override
    public void deleteImage(Long id) {
        Image existingImage = imageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Image not found with id " + id));
        imageRepository.delete(existingImage);
    }

    private ImageResponseDTO mapToResponse(Image image) {
        ImageResponseDTO dto = new ImageResponseDTO();
        dto.setImageId(image.getImageId());
        dto.setImageUrl(image.getImageUrl());
        dto.setProductName(image.getProduct().getProductName());
        return dto;
    }
}
