package com.api.tpo.marketplace.service.Implementations;

import java.io.IOException;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestTemplate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpEntity;

import com.api.tpo.marketplace.entity.Image;
import com.api.tpo.marketplace.entity.Product;
import com.api.tpo.marketplace.entity.dto.ImageRequestDTO;
import com.api.tpo.marketplace.entity.dto.ImageResponseDTO;
import com.api.tpo.marketplace.exceptions.ResourceNotFoundException;
import com.api.tpo.marketplace.repository.ImageRepository;
import com.api.tpo.marketplace.repository.ProductRepository;
import com.api.tpo.marketplace.service.Interfaces.ImageService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ImageServiceImpl implements ImageService {

    private final ImageRepository imageRepository;
    private final ProductRepository productRepository;

    @Override
    public ImageResponseDTO createImage(MultipartFile file, Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + productId));
        String fileName = file.getOriginalFilename();
        if (fileName == null || fileName.isEmpty()) {
            throw new IllegalArgumentException("File name is required");
        }
        String bucketUrl = "https://wovycdzhwpbyrkwubnkx.supabase.co/storage/v1/object/imagenes/" + fileName;
        String bearerToken = "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6IndvdnljZHpod3BieXJrd3Vibmt4Iiwicm9sZSI6InNlcnZpY2Vfcm9sZSIsImlhdCI6MTc1NjgzNDIzMiwiZXhwIjoyMDcyNDEwMjMyfQ.5z333-X2EvOpJ1inWsGRLw-R3fX7d8Ky6KfIiovXL24";

        // Subir la imagen al bucket usando RestTemplate
        RestTemplate restTemplate = new RestTemplate();
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set(HttpHeaders.AUTHORIZATION, bearerToken);
            headers.setContentType(MediaType.parseMediaType(
                    file.getContentType() != null ? file.getContentType() : MediaType.APPLICATION_OCTET_STREAM_VALUE));
            HttpEntity<byte[]> requestEntity = new HttpEntity<>(file.getBytes(), headers);
            var response = restTemplate.postForEntity(bucketUrl, requestEntity, String.class);
            if (!response.getStatusCode().is2xxSuccessful()) {
                throw new RuntimeException("Error uploading image to bucket: " + response.getStatusCode());
            }
        } catch (IOException e) {
            throw new RuntimeException("Error reading file for upload", e);
        }

        Image image = new Image();
        image.setImageUrl(bucketUrl);
        image.setProduct(product);
        Image saved = imageRepository.save(image);
        return mapToResponse(saved);
    }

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
    public Page<ImageResponseDTO> getAllImages(Pageable pageable) {
        return imageRepository.findAll(pageable).map(this::mapToResponse);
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