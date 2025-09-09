package com.api.tpo.marketplace.ServiceImplTests;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.Optional;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.api.tpo.marketplace.entity.Publication;
import com.api.tpo.marketplace.entity.Product;
import com.api.tpo.marketplace.entity.dto.PublicationRequestDTO;
import com.api.tpo.marketplace.repository.PublicationRepository;
import com.api.tpo.marketplace.repository.ProductRepository;
import com.api.tpo.marketplace.service.Implementations.PublicationServiceImpl;

public class PublicationServiceImplTest {

    @Mock
    private PublicationRepository publicationRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private PublicationServiceImpl publicationService;

    private Product persistenceMemory;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        persistenceMemory = new Product();
        persistenceMemory.setProductId(1L);
        persistenceMemory.setProductName("La persistencia de la memoria");
    }

    @Test
    void testCreatePublication() {
        PublicationRequestDTO dto = new PublicationRequestDTO();
        dto.setProductId(1L);
        dto.setPrice(1000000.0);
        dto.setDiscount(0);
        dto.setState(true);
        dto.setPublicationDate(LocalDate.of(1931,4,1));
        dto.setPublicationType("Art Sale");

        when(productRepository.findById(1L)).thenReturn(Optional.of(persistenceMemory));

        Publication saved = new Publication();
        saved.setPublicationId(1L);
        saved.setPrice(dto.getPrice());
        saved.setDiscount(dto.getDiscount());
        saved.setState(dto.isState());
        saved.setPublicationDate(dto.getPublicationDate());
        saved.setPublicationType(dto.getPublicationType());
        saved.setProduct(persistenceMemory);

        when(publicationRepository.save(any(Publication.class))).thenReturn(saved);

        var response = publicationService.createPublication(dto);
        assertNotNull(response);
        assertEquals("La persistencia de la memoria", response.getProductName());
        assertEquals(1L, response.getPublicationId());
    }

    @Test
    void testGetAllPublications() {
        Publication pub = new Publication();
        pub.setPublicationId(1L);
        pub.setProduct(persistenceMemory);

        Pageable pageable = PageRequest.of(0,10);
        when(publicationRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of(pub)));

        var page = publicationService.getAllPublications(pageable);
        assertEquals(1, page.getContent().size());
    }

}

