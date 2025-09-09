package com.api.tpo.marketplace.ServiceImplTests;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.api.tpo.marketplace.entity.Purchase;
import com.api.tpo.marketplace.entity.PurchaseDetail;
import com.api.tpo.marketplace.entity.Publication;
import com.api.tpo.marketplace.entity.dto.PurchaseDetailRequestDTO;
import com.api.tpo.marketplace.repository.PurchaseDetailsRepository;
import com.api.tpo.marketplace.repository.PurchaseRepository;
import com.api.tpo.marketplace.repository.PublicationRepository;
import com.api.tpo.marketplace.service.Implementations.PurchaseDetailsServiceImpl;

public class PurchaseDetailsServiceImplTest {

    @Mock
    private PurchaseDetailsRepository purchaseDetailsRepository;

    @Mock
    private PurchaseRepository purchaseRepository;

    @Mock
    private PublicationRepository publicationRepository;

    @InjectMocks
    private PurchaseDetailsServiceImpl purchaseDetailsService;

    private Purchase purchase;
    private Publication publication;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        purchase = new Purchase();
        purchase.setPurchaseId(1L);

        publication = new Publication();
        publication.setPublicationId(1L);
    }

    @Test
    void testCreatePurchaseDetail() {
        PurchaseDetailRequestDTO dto = new PurchaseDetailRequestDTO();
        dto.setPurchaseId(1L);
        dto.setPublicationId(1L);
        dto.setAmount(2);
        dto.setUnitPrice(100.0);

        when(purchaseRepository.findById(1L)).thenReturn(Optional.of(purchase));
        when(publicationRepository.findById(1L)).thenReturn(Optional.of(publication));

        PurchaseDetail saved = new PurchaseDetail();
        saved.setPurchaseDetailId(1L);
        saved.setPurchase(purchase);
        saved.setPublication(publication);
        saved.setAmount(2);
        saved.setUnitPrice(100.0);

        when(purchaseDetailsRepository.save(any(PurchaseDetail.class))).thenReturn(saved);

        var response = purchaseDetailsService.createPurchaseDetail(dto);
        assertNotNull(response);
        assertEquals(1L, response.getPurchaseDetailId());
        assertEquals(2, response.getAmount());
    }

    @Test
    void testGetAllPurchaseDetails() {
        PurchaseDetail detail = new PurchaseDetail();
        detail.setPurchaseDetailId(1L);
        detail.setPurchase(purchase);
        detail.setPublication(publication);

        Pageable pageable = PageRequest.of(0,10);
        when(purchaseDetailsRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of(detail)));

        var page = purchaseDetailsService.getAllPurchaseDetails(pageable);
        assertEquals(1, page.getContent().size());
    }
}
