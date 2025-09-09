package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.api.tpo.marketplace.entity.dto.AuthorRequestDTO;
import com.api.tpo.marketplace.entity.dto.AuthorResponseDTO;

public interface AuthorService {
    AuthorResponseDTO createAuthor(AuthorRequestDTO dto);

    AuthorResponseDTO getAuthorById(Long id);

    Page<AuthorResponseDTO> getAllAuthors(Pageable pageable);

    AuthorResponseDTO updateAuthor(Long id, AuthorRequestDTO dto);

    void deleteAuthor(Long id);

    AuthorResponseDTO getAuthorByName(String name);

    List<AuthorResponseDTO> getAuthorsByNationality(String nationality);
}
