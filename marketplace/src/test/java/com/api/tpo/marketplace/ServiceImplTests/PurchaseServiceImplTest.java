package com.api.tpo.marketplace.ServiceImplTests;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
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
import com.api.tpo.marketplace.entity.User;
import com.api.tpo.marketplace.entity.dto.PurchaseRequestDTO;
import com.api.tpo.marketplace.repository.PurchaseDetailsRepository;
import com.api.tpo.marketplace.repository.PurchaseRepository;
import com.api.tpo.marketplace.repository.UserRepository;
import com.api.tpo.marketplace.service.Implementations.PurchaseServiceImpl;

public class PurchaseServiceImplTest {

    @Mock
    private PurchaseRepository purchaseRepository;

    @Mock
    private PurchaseDetailsRepository purchaseDetailsRepository;

    @Mock
    private UserRepository userRepository;
    
    @InjectMocks
    private PurchaseServiceImpl purchaseService;

    private User buyer;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        buyer = new User();
        buyer.setUserId(1L);
        buyer.setName("Buyer Name");
    }

    @Test
    void testCreatePurchase() {
        PurchaseRequestDTO dto = new PurchaseRequestDTO();
        dto.setBuyerId(1L);
        dto.setTotalAmount(5000);
        dto.setPurchaseState("Pending");
        dto.setDate(LocalDate.now());
        dto.setMailingAddress("Address 123");

        when(userRepository.findById(1L)).thenReturn(Optional.of(buyer));

        Purchase saved = new Purchase();
        saved.setPurchaseId(1L);
        saved.setBuyer(buyer);
        saved.setTotalAmount(dto.getTotalAmount());
        saved.setPurchaseState(dto.getPurchaseState());
        saved.setDate(dto.getDate());
        saved.setMailingAddress(dto.getMailingAddress());

        when(purchaseRepository.save(any(Purchase.class))).thenReturn(saved);

        var response = purchaseService.createPurchase(dto);
        assertNotNull(response);
        assertEquals(1L, response.getPurchaseId());
        assertEquals("Buyer Name", response.getBuyerName());
    }

    @Test
    void testGetAllPurchases() {
        Purchase purchase = new Purchase();
        purchase.setPurchaseId(1L);
        purchase.setBuyer(buyer);

        Pageable pageable = PageRequest.of(0,10);
        when(purchaseRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of(purchase)));

        var page = purchaseService.getAllPurchases(pageable);
        assertEquals(1, page.getContent().size());
    }
}

