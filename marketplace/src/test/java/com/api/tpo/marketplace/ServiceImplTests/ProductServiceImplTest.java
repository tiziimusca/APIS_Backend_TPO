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

import com.api.tpo.marketplace.entity.Author;
import com.api.tpo.marketplace.entity.Product;
import com.api.tpo.marketplace.entity.dto.ProductRequestDTO;
import com.api.tpo.marketplace.repository.AuthorRepository;
import com.api.tpo.marketplace.repository.ProductRepository;
import com.api.tpo.marketplace.service.Implementations.ProductServiceImpl;

public class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    private Author dali;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        dali = new Author();
        dali.setId(1L);
        dali.setName("Salvador");
    }

    @Test
    void testCreateProduct() {
        ProductRequestDTO dto = new ProductRequestDTO();
        dto.setProductName("La persistencia de la memoria");
        dto.setAuthorId(1L);
        dto.setCreationDate(LocalDate.of(1931,4,1));
        dto.setDescription("Surreal painting");

        when(authorRepository.findById(1L)).thenReturn(Optional.of(dali));

        Product saved = new Product();
        saved.setProductId(1L);
        saved.setProductName(dto.getProductName());
        saved.setAuthor(dali);
        saved.setCreationDate(dto.getCreationDate());
        saved.setDescription(dto.getDescription());

        when(productRepository.save(any(Product.class))).thenReturn(saved);

        var response = productService.createProduct(dto);
        assertNotNull(response);
        assertEquals("Salvador", response.getAuthorName());
        assertEquals("La persistencia de la memoria", response.getProductName());
    }

    @Test
    void testGetAllProducts() {
        Product product = new Product();
        product.setProductId(1L);
        product.setProductName("La persistencia de la memoria");
        product.setAuthor(dali);

        Pageable pageable = PageRequest.of(0,10);
        when(productRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of(product)));

        var page = productService.getAllProducts(pageable);
        assertEquals(1, page.getContent().size());
    }

}
