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

import com.api.tpo.marketplace.entity.Favourite;
import com.api.tpo.marketplace.entity.Publication;
import com.api.tpo.marketplace.entity.User;
import com.api.tpo.marketplace.entity.dto.FavouriteRequestDTO;
import com.api.tpo.marketplace.repository.FavouriteRepository;
import com.api.tpo.marketplace.repository.PublicationRepository;
import com.api.tpo.marketplace.repository.UserRepository;
import com.api.tpo.marketplace.service.Implementations.FavouriteServiceImpl;

public class FavouriteServiceImplTest {

    @Mock
    private FavouriteRepository favouriteRepository;

    @Mock
    private PublicationRepository publicationRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private FavouriteServiceImpl favouriteService;

    private User dali;
    private Publication persistenceMemory;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        dali = new User();
        dali.setUserId(1L);
        dali.setName("Salvador");
        dali.setSurname("Dali");
        dali.setEmail("dali@art.com");

        persistenceMemory = new Publication();
        persistenceMemory.setPublicationId(1L);
        persistenceMemory.setPublicationType("Art Sale");
    }

    @Test
    void testCreateFavourite() {
        FavouriteRequestDTO dto = new FavouriteRequestDTO();
        dto.setUserId(1L);
        dto.setPublicationId(1L);

        when(publicationRepository.findById(1L)).thenReturn(Optional.of(persistenceMemory));
        when(userRepository.findById(1L)).thenReturn(Optional.of(dali));

        Favourite saved = new Favourite();
        saved.setFavouriteId(1L);
        saved.setUser(dali);
        saved.setPublication(persistenceMemory);

        when(favouriteRepository.save(any(Favourite.class))).thenReturn(saved);

        var response = favouriteService.createFavourite(dto);
        assertNotNull(response);
        assertEquals(1L, response.getFavouriteId());
        assertEquals("Salvador Dali", response.getUserName());
    }

    @Test
    void testGetAllFavourites() {
        Favourite f1 = new Favourite();
        f1.setFavouriteId(1L);
        f1.setUser(dali);
        f1.setPublication(persistenceMemory);

        Pageable pageable = PageRequest.of(0,10);
        when(favouriteRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of(f1)));

        var page = favouriteService.getAllFavourites(pageable);
        assertEquals(1, page.getContent().size());
    }

}

