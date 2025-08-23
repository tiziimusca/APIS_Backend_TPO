package com.api.tpo.marketplace.service.Implementations;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.tpo.marketplace.entity.Image;
import com.api.tpo.marketplace.repository.ImageRepository;
import com.api.tpo.marketplace.service.Interfaces.ImageService;

@Service
public class ImageServiceImpl implements ImageService {

    @Autowired
    private ImageRepository imageRepository;

    @Override
    public Image createImage(Image image) {
        return imageRepository.save(image);
    }

    @Override
    public Image getImageById(Long id) {
        return imageRepository.findById(id).orElse(null);
    }

    @Override
    public List<Image> getAllImages() {
        return imageRepository.findAll();
    }

    @Override
    public Image updateImage(Long id, Image image) {
        if (imageRepository.existsById(id)) {
            image.setImageId(id);
            return imageRepository.save(image);
        }
        return null;
    }

    @Override
    public void deleteImage(Long id) {
        if (imageRepository.existsById(id)) {
            imageRepository.deleteById(id);
        }
    }

}
