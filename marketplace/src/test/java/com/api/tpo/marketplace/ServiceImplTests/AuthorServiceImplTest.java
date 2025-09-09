package com.api.tpo.marketplace.ServiceImplTests;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.util.List;

import com.api.tpo.marketplace.entity.Author;
import com.api.tpo.marketplace.entity.Product;
import com.api.tpo.marketplace.entity.dto.AuthorRequestDTO;
import com.api.tpo.marketplace.entity.dto.AuthorResponseDTO;
import com.api.tpo.marketplace.repository.AuthorRepository;
import com.api.tpo.marketplace.repository.ProductRepository;
import com.api.tpo.marketplace.service.Implementations.AuthorServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

class AuthorServiceImplTest {

    @Mock
    private AuthorRepository authorRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private AuthorServiceImpl authorService;

    private Author daVinci;
    private Author dali;
    private Product monaLisa;
    private Product persistencia;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        daVinci = new Author();
        daVinci.setId(1L);
        daVinci.setName("Leonardo");
        daVinci.setSurname("Da Vinci");
        daVinci.setBirthDate(LocalDate.of(1452, 4, 15));
        daVinci.setDeathDate(LocalDate.of(1519, 5, 2));
        daVinci.setNationality("Italian");
        daVinci.setBirthPlace("Vinci");

        monaLisa = new Product();
        monaLisa.setProductId(1L);
        monaLisa.setProductName("Mona Lisa");
        monaLisa.setDescription("Retrato renacentista");
        monaLisa.setCathegory("Pintura");
        monaLisa.setAuthor(daVinci);
        monaLisa.setCreationDate(LocalDate.of(1503, 1, 1));
        monaLisa.setTechnic("Óleo sobre lienzo");

        daVinci.setProducts(List.of(monaLisa));

        dali = new Author();
        dali.setId(2L);
        dali.setName("Salvador");
        dali.setSurname("Dalí");
        dali.setBirthDate(LocalDate.of(1904, 5, 11));
        dali.setDeathDate(LocalDate.of(1989, 1, 23));
        dali.setNationality("Spanish");
        dali.setBirthPlace("Figueres");

        persistencia = new Product();
        persistencia.setProductId(2L);
        persistencia.setProductName("La persistencia de la memoria");
        persistencia.setDescription("Obra surrealista de Dalí");
        persistencia.setCathegory("Pintura");
        persistencia.setAuthor(dali);
        persistencia.setCreationDate(LocalDate.of(1931, 1, 1));
        persistencia.setTechnic("Óleo sobre lienzo");

        dali.setProducts(List.of(persistencia));
    }

    @Test
    void testCreateAuthor() {
        AuthorRequestDTO dto = new AuthorRequestDTO();
        dto.setName("Vincent");
        dto.setSurname("Van Gogh");
        dto.setBirthDate(LocalDate.of(1853, 3, 30));
        dto.setDeathDate(LocalDate.of(1890, 7, 29));
        dto.setNationality("Dutch");
        dto.setBirthPlace("Zundert");

        Author saved = new Author();
        saved.setId(3L);
        saved.setName(dto.getName());
        saved.setSurname(dto.getSurname());
        saved.setBirthDate(dto.getBirthDate());
        saved.setDeathDate(dto.getDeathDate());
        saved.setNationality(dto.getNationality());
        saved.setBirthPlace(dto.getBirthPlace());

        when(authorRepository.save(any(Author.class))).thenReturn(saved);

        AuthorResponseDTO result = authorService.createAuthor(dto);

        assertNotNull(result);
        assertEquals("Vincent", result.getName());
        assertEquals(3L, result.getId());
    }

    @Test
    void testGetAllAuthors() {
        Page<Author> page = new PageImpl<>(List.of(daVinci, dali));
        when(authorRepository.findAll(any(Pageable.class))).thenReturn(page);

        Page<AuthorResponseDTO> result = authorService.getAllAuthors(Pageable.unpaged());

        assertEquals(2, result.getContent().size());
    }
}
