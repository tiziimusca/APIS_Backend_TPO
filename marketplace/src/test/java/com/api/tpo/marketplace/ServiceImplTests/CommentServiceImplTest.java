package com.api.tpo.marketplace.ServiceImplTests;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.api.tpo.marketplace.entity.Comment;
import com.api.tpo.marketplace.entity.Publication;
import com.api.tpo.marketplace.entity.User;
import com.api.tpo.marketplace.entity.dto.CommentRequestDTO;
import com.api.tpo.marketplace.repository.CommentRepository;
import com.api.tpo.marketplace.repository.PublicationRepository;
import com.api.tpo.marketplace.repository.UserRepository;
import com.api.tpo.marketplace.service.Implementations.CommentServiceImpl;

import java.util.List;

public class CommentServiceImplTest {

    @Mock
    private CommentRepository commentRepository;

    @Mock
    private PublicationRepository publicationRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private CommentServiceImpl commentService;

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
        dali.setPassword("password");
        dali.setBirthDate(LocalDate.of(1904, 5, 11));

        persistenceMemory = new Publication();
        persistenceMemory.setPublicationId(1L);
        persistenceMemory.setPublicationType("Art Sale");
        persistenceMemory.setPrice(1000000);
        persistenceMemory.setState(true);
        persistenceMemory.setPublicationDate(LocalDate.of(1931, 4, 1));
    }

    @Test
    void testCreateComment() {
        CommentRequestDTO dto = new CommentRequestDTO();
        dto.setDescription("Increible!");
        dto.setCommentDate(LocalDate.of(2025, 1, 1));
        dto.setPublicationId(1L);
        dto.setUserId(1L);

        when(publicationRepository.findById(1L)).thenReturn(Optional.of(persistenceMemory));
        when(userRepository.findById(1L)).thenReturn(Optional.of(dali));

        Comment savedComment = new Comment();
        savedComment.setCommentId(1L);
        savedComment.setDescription(dto.getDescription());
        savedComment.setCommentDate(dto.getCommentDate());
        savedComment.setPublication(persistenceMemory);
        savedComment.setUser(dali);

        when(commentRepository.save(any(Comment.class))).thenReturn(savedComment);

        var response = commentService.createComment(dto);
        assertNotNull(response);
        assertEquals("Increible!", response.getDescription());
        assertEquals("Salvador Dali", response.getUserName());
        assertEquals(1L, response.getPublicationId());
    }

    @Test
    void testGetAllComments() {
        Comment c1 = new Comment();
        c1.setCommentId(1L);
        c1.setDescription("Sorprendente!");
        c1.setUser(dali);
        c1.setPublication(persistenceMemory);
        c1.setCommentDate(LocalDate.of(2025,1,1));

        Pageable pageable = PageRequest.of(0,10);
        when(commentRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of(c1)));

        var page = commentService.getAllComments(pageable);
        assertEquals(1, page.getContent().size());
    }

}

