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

import com.api.tpo.marketplace.entity.Verification;
import com.api.tpo.marketplace.entity.Product;
import com.api.tpo.marketplace.entity.User;
import com.api.tpo.marketplace.entity.Author;
import com.api.tpo.marketplace.entity.dto.VerificationRequestDTO;
import com.api.tpo.marketplace.repository.VerificationRepository;
import com.api.tpo.marketplace.repository.ProductRepository;
import com.api.tpo.marketplace.repository.UserRepository;
import com.api.tpo.marketplace.service.Implementations.VerificationServiceImpl;

public class VerificationServiceImplTest {

    @Mock
    private VerificationRepository verificationRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private VerificationServiceImpl verificationService;

    private Product product;
    private User critic;
    private Author daVinci;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        daVinci = new Author();
        daVinci.setId(1L);
        daVinci.setName("Leonardo");
        daVinci.setSurname("da Vinci");
        daVinci.setBirthDate(LocalDate.of(1452, 4, 15));
        daVinci.setDeathDate(LocalDate.of(1519, 5, 2));
        daVinci.setNationality("Italian");
        daVinci.setBirthPlace("Vinci");


        product = new Product();
        product.setProductId(1L);
        product.setProductName("Mona Lisa");
        product.setDescription("Retrato renacentista");
        product.setCathegory("Pintura");
        product.setAuthor(daVinci);
        product.setCreationDate(LocalDate.of(1503, 1, 1));
        product.setTechnic("Óleo sobre lienzo");

        critic = new User();
        critic.setUserId(1L);
        critic.setName("Art Critic");
        critic.setEmail("critic@example.com");
        critic.setBirthDate(LocalDate.of(1980, 6, 15));
    }

    @Test
    void testCreateVerification() {
        VerificationRequestDTO dto = new VerificationRequestDTO();
        dto.setProductId(1L);
        dto.setCriticId(1L);
        dto.setDescription("Impresionante obra!");

        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(userRepository.findById(1L)).thenReturn(Optional.of(critic));

        Verification saved = new Verification();
        saved.setVerificationId(1L);
        saved.setProduct(product);
        saved.setCritic(critic);
        saved.setDescription("Impresionante obra!");

        when(verificationRepository.save(any(Verification.class))).thenReturn(saved);

        var response = verificationService.createVerification(dto);
        assertNotNull(response);
        assertEquals("Impresionante obra!", response.getDescription());
        assertEquals(1L, response.getVerificationId());
    }
    @Test
    void testGetAllVerifications() {
        Verification v1 = new Verification();
        v1.setVerificationId(1L);
        v1.setProduct(product);
        v1.setCritic(critic);
        v1.setDescription("Obra maestra");
        v1.setVerificationDate(LocalDate.of(2023, 1, 1));


        Pageable pageable = PageRequest.of(0, 10);
        when(verificationRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of(v1)));

        var page = verificationService.getAllVerifications(pageable);
        assertNotNull(page);
        assertEquals(1, page.getContent().size());
    }
}