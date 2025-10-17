package com.api.tpo.marketplace.service.Implementations;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.api.tpo.marketplace.entity.Author;
import com.api.tpo.marketplace.entity.Product;
import com.api.tpo.marketplace.entity.dto.AuthorRequestDTO;
import com.api.tpo.marketplace.entity.dto.AuthorResponseDTO;
import com.api.tpo.marketplace.repository.AuthorRepository;
import com.api.tpo.marketplace.repository.ProductRepository;
import com.api.tpo.marketplace.service.Interfaces.AuthorService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;
    private final ProductRepository productRepository;

    @Override
    public AuthorResponseDTO createAuthor(AuthorRequestDTO dto) {
        Author author = new Author();
        author.setName(dto.getName());
        author.setSurname(dto.getSurname());
        author.setBio(dto.getBio());
        author.setBirthDate(dto.getBirthDate());
        author.setDeathDate(dto.getDeathDate());
        author.setNationality(dto.getNationality());
        author.setBirthPlace(dto.getBirthPlace());
        if (dto.getBirthDate() != null && dto.getBirthDate().isAfter(LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Birth date cannot be in the future.");
        }
        if (dto.getBirthDate() != null && dto.getDeathDate() != null
                && dto.getBirthDate().isAfter(dto.getDeathDate())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Birth date must be before death date.");
        }
        // Relacionar productos existentes
        if (dto.getProductIds() != null && !dto.getProductIds().isEmpty()) {
            List<Product> products = productRepository.findAllById(dto.getProductIds());
            author.setProducts(products);
        }

        Author saved = authorRepository.save(author);
        return mapToResponse(saved);
    }

    @Override
    public AuthorResponseDTO getAuthorById(Long id) {
        Author author = authorRepository.findById(id).orElse(null);
        return author != null ? mapToResponse(author) : null;
    }

    @Override
    public Page<AuthorResponseDTO> getAllAuthors(Pageable pageable) {
        return authorRepository.findAll(pageable).map(this::mapToResponse);
    }

    @Override
    public AuthorResponseDTO updateAuthor(Long id, AuthorRequestDTO dto) {
        return authorRepository.findById(id).map(existing -> {
            existing.setName(dto.getName());
            existing.setSurname(dto.getSurname());
            existing.setBio(dto.getBio());
            existing.setBirthDate(dto.getBirthDate());
            existing.setDeathDate(dto.getDeathDate());
            existing.setNationality(dto.getNationality());
            existing.setBirthPlace(dto.getBirthPlace());
            if (dto.getBirthDate() != null && dto.getBirthDate().isAfter(LocalDate.now())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Birth date cannot be in the future.");
            }
            if (dto.getBirthDate() != null && dto.getDeathDate() != null
                    && dto.getBirthDate().isAfter(dto.getDeathDate())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Birth date must be before death date.");
            }
            if (dto.getProductIds() != null) {
                List<Product> products = productRepository.findAllById(dto.getProductIds());
                existing.setProducts(products);
            }

            Author updated = authorRepository.save(existing);
            return mapToResponse(updated);
        }).orElse(null);
    }

    @Override
    public void deleteAuthor(Long id) {
        if (authorRepository.existsById(id)) {
            authorRepository.deleteById(id);
        }
    }

    @Override
    public AuthorResponseDTO getAuthorByName(String name) {
        Author author = authorRepository.findByNameContainingAllIgnoringCase(name);
        return author != null ? mapToResponse(author) : null;
    }

    private AuthorResponseDTO mapToResponse(Author author) {
        AuthorResponseDTO dto = new AuthorResponseDTO();
        dto.setId(author.getId());
        dto.setName(author.getName());
        dto.setSurname(author.getSurname());
        dto.setNationality(author.getNationality());
        dto.setBirthPlace(author.getBirthPlace());
        dto.setBirthDate(author.getBirthDate());
        dto.setDeathDate(author.getDeathDate());
        dto.setBio(author.getBio());

        if (author.getProducts() != null) {
            List<String> productNames = author.getProducts().stream()
                    .map(Product::getProductName)
                    .toList();
            dto.setProductNames(productNames);
        }
        return dto;
    }

    public List<AuthorResponseDTO> getAuthorsByNationality(String nationality) {
        return authorRepository.findByNationalityAllIgnoreCase(nationality).stream()
                .map(this::mapToResponse)
                .toList();
    }
}
