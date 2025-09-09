package com.api.tpo.marketplace.ServiceImplTests;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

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

import com.api.tpo.marketplace.entity.Inventory;
import com.api.tpo.marketplace.entity.Product;
import com.api.tpo.marketplace.entity.User;
import com.api.tpo.marketplace.entity.dto.InventoryRequestDTO;
import com.api.tpo.marketplace.repository.InventoryRepository;
import com.api.tpo.marketplace.repository.ProductRepository;
import com.api.tpo.marketplace.repository.UserRepository;
import com.api.tpo.marketplace.service.Implementations.InventoryServiceImpl;

public class InventoryServiceImplTest {

    @Mock
    private InventoryRepository inventoryRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private InventoryServiceImpl inventoryService;

    private User dali;
    private Product persistenceMemory;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        dali = new User();
        dali.setUserId(1L);
        dali.setName("Salvador");

        persistenceMemory = new Product();
        persistenceMemory.setProductId(1L);
        persistenceMemory.setProductName("La persistencia de la memoria");
    }

    @Test
    void testCreateInventory() {
        InventoryRequestDTO dto = new InventoryRequestDTO();
        dto.setUserId(1L);
        dto.setProductId(1L);
        dto.setStock(5);

        when(userRepository.findById(1L)).thenReturn(Optional.of(dali));
        when(productRepository.findById(1L)).thenReturn(Optional.of(persistenceMemory));

        Inventory saved = new Inventory();
        saved.setInventoryId(1L);
        saved.setStock(5);
        saved.setUser(dali);
        saved.setProduct(persistenceMemory);

        when(inventoryRepository.save(any(Inventory.class))).thenReturn(saved);

        var response = inventoryService.createInventory(dto);
        assertNotNull(response);
        assertEquals(1L, response.getInventoryId());
        assertEquals("Salvador", response.getUserName());
        assertEquals("La persistencia de la memoria", response.getProductName());
    }

    @Test
    void testGetAllInventories() {
        Inventory inv = new Inventory();
        inv.setInventoryId(1L);
        inv.setStock(5);
        inv.setUser(dali);
        inv.setProduct(persistenceMemory);

        Pageable pageable = PageRequest.of(0,10);
        when(inventoryRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of(inv)));

        var page = inventoryService.getAllInventories(pageable);
        assertEquals(1, page.getContent().size());
    }

}
