package com.api.tpo.marketplace.ServiceImplTests;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.api.tpo.marketplace.entity.User;
import com.api.tpo.marketplace.entity.dto.UserRequestDTO;
import com.api.tpo.marketplace.repository.UserRepository;
import com.api.tpo.marketplace.service.Implementations.UserServiceImpl;

public class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    private User dali;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        dali = new User();
        dali.setUserId(1L);
        dali.setName("Salvador");
    }

    @Test
    void testCreateUser() {
        UserRequestDTO dto = new UserRequestDTO();
        dto.setName("Salvador");
        dto.setEmail("salvador@example.com");
        dto.setBirthDate(LocalDate.of(1904, 1, 1));

        when(userRepository.existsByEmail(dto.getEmail())).thenReturn(false);

        User saved = new User();
        saved.setUserId(1L);
        saved.setName("Salvador");
        saved.setEmail(dto.getEmail());

        when(userRepository.save(any(User.class))).thenReturn(saved);

        var response = userService.createUser(dto);
        assertNotNull(response);
        assertEquals("Salvador", response.getName());
        assertEquals(1L, response.getUserId());
    }

    @Test
    void testGetAllUsers() {
        Pageable pageable = PageRequest.of(0,10);
        when(userRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of(dali)));

        var page = userService.getAllUsers(pageable);
        assertEquals(1, page.getContent().size());
    }
}

