package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import com.api.tpo.marketplace.entity.dto.ImageRequestDTO;
import com.api.tpo.marketplace.entity.dto.ImageResponseDTO;
import org.springframework.web.multipart.MultipartFile;

public interface ImageService {
    ImageResponseDTO createImage(MultipartFile file, Long productId);

    ImageResponseDTO getImageById(Long id);

    List<ImageResponseDTO> getAllImages();

    ImageResponseDTO updateImage(Long id, ImageRequestDTO image);

    void deleteImage(Long id);
}