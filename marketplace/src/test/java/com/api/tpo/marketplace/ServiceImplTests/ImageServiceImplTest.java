package com.api.tpo.marketplace.ServiceImplTests;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.api.tpo.marketplace.entity.Image;
import com.api.tpo.marketplace.entity.Product;
import com.api.tpo.marketplace.entity.dto.ImageRequestDTO;
import com.api.tpo.marketplace.repository.ImageRepository;
import com.api.tpo.marketplace.repository.ProductRepository;
import com.api.tpo.marketplace.service.Implementations.ImageServiceImpl;

import java.time.LocalDate;
import java.util.List;

public class ImageServiceImplTest {

    @Mock
    private ImageRepository imageRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ImageServiceImpl imageService;

    private Product persistenceMemory;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        persistenceMemory = new Product();
        persistenceMemory.setProductId(1L);
        persistenceMemory.setProductName("La persistencia de la memoria");
        persistenceMemory.setCreationDate(LocalDate.of(1931, 4, 1));
    }

    @Test
    void testCreateImageWithDTO() {
        ImageRequestDTO dto = new ImageRequestDTO();
        dto.setProductId(1L);
        dto.setImageUrl("https://example.com/image.png");

        when(productRepository.findById(1L)).thenReturn(Optional.of(persistenceMemory));

        Image saved = new Image();
        saved.setImageId(1L);
        saved.setImageUrl(dto.getImageUrl());
        saved.setProduct(persistenceMemory);

        when(imageRepository.save(any(Image.class))).thenReturn(saved);

        var response = imageService.createImage(dto);
        assertNotNull(response);
        assertEquals(1L, response.getImageId());
        assertEquals("La persistencia de la memoria", response.getProductName());
    }

    @Test
    void testGetAllImages() {
        Image i1 = new Image();
        i1.setImageId(1L);
        i1.setImageUrl("https://example.com/image.png");
        i1.setProduct(persistenceMemory);

        Pageable pageable = PageRequest.of(0,10);
        when(imageRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of(i1)));

        var page = imageService.getAllImages(pageable);
        assertEquals(1, page.getContent().size());
    }

}
