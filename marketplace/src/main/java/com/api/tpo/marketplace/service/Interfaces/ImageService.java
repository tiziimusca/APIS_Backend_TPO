package com.api.tpo.marketplace.service.Interfaces;

import com.api.tpo.marketplace.entity.dto.ImageRequestDTO;
import com.api.tpo.marketplace.entity.dto.ImageResponseDTO;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

public interface ImageService {
    ImageResponseDTO createImage(MultipartFile file, Long productId);

    ImageResponseDTO getImageById(Long id);

    Page<ImageResponseDTO> getAllImages(Pageable pageable);

    ImageResponseDTO updateImage(Long id, ImageRequestDTO image);

    void deleteImage(Long id);
}