package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import com.api.tpo.marketplace.entity.Image;

public interface ImageService {
    Image createImage(Image image);

    Image getImageById(Long id);

    List<Image> getAllImages();

    Image updateImage(Long id, Image image);

    void deleteImage(Long id);
}
