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
import com.api.tpo.marketplace.entity.dto.ProductRequestDTO;
import com.api.tpo.marketplace.entity.dto.ProductResponseDTO;
import com.api.tpo.marketplace.exceptions.ResourceNotFoundException;
import com.api.tpo.marketplace.repository.AuthorRepository;
import com.api.tpo.marketplace.repository.ProductRepository;
import com.api.tpo.marketplace.repository.ImageRepository;
import com.api.tpo.marketplace.service.Interfaces.ProductService;
import com.api.tpo.marketplace.entity.Image;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final AuthorRepository authorRepository;
    private final ImageRepository imageRepository;

    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO dto) {
        Product product = new Product();
        product.setProductName(dto.getProductName());
        product.setDescription(dto.getDescription());
        product.setCathegory(dto.getCathegory());
        Author author = authorRepository.findById(dto.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id " + dto.getAuthorId()));
        product.setAuthor(author);
        product.setCreationDate(dto.getCreationDate());
        product.setTechnic(dto.getTechnic());
        product.setPictureState(dto.getPictureState());
        if (dto.getCreationDate() != null && dto.getCreationDate().isAfter(java.time.LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Creation date cannot be in the future.");
        }

        return mapToResponse(productRepository.save(product));
    }

    private ProductResponseDTO mapToResponse(Product product) {
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setProductId(product.getProductId());
        dto.setProductName(product.getProductName());
        dto.setDescription(product.getDescription());
        dto.setCathegory(product.getCathegory());
        dto.setAuthorName(product.getAuthor().getName() + " " + product.getAuthor().getSurname());
        dto.setCreationDate(product.getCreationDate());
        dto.setTechnic(product.getTechnic());
        dto.setPictureState(product.getPictureState());
        // Obtener las URLs de las imágenes asociadas
        List<String> imageUrls = product.getImages() != null
                ? product.getImages().stream().map(Image::getImageUrl).toList()
                : imageRepository.findByProduct(product).stream().map(Image::getImageUrl).toList();
        dto.setImageUrls(imageUrls);
        return dto;
    }

    @Override
    public ProductResponseDTO getProductById(Long id) {
        Product product = productRepository.findById(id).orElse(null);
        return product != null ? mapToResponse(product) : null;
    }

    @Override
    public Page<ProductResponseDTO> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable).map(this::mapToResponse);
    }

    @Override
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO product) {
        return productRepository.findById(id).map(existingProduct -> {
            existingProduct.setProductName(product.getProductName());
            if (product.getCreationDate() != null && product.getCreationDate().isAfter(java.time.LocalDate.now())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Creation date cannot be in the future.");
            }
            existingProduct.setDescription(product.getDescription());
            existingProduct.setCathegory(product.getCathegory());
            Author author = authorRepository.findById(product.getAuthorId()).orElseThrow(
                    () -> new ResourceNotFoundException("Author not found with id " + product.getAuthorId()));
            existingProduct.setAuthor(author);
            existingProduct.setCreationDate(product.getCreationDate());
            existingProduct.setTechnic(product.getTechnic());
            existingProduct.setPictureState(product.getPictureState());
            Product updated = productRepository.save(existingProduct);
            return mapToResponse(updated);
        }).orElse(null);
    }

    @Override
    public void deleteProduct(Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
        }
    }

    @Override
    public Product getProductEntityById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    @Override
    public List<ProductResponseDTO> getProductsByName(String productName) {
        List<Product> products = productRepository.searchByName(productName);
        return products.stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<ProductResponseDTO> getProductsByDescription(String description) {
        List<Product> products = productRepository.searchByDescription(description);
        return products.stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<ProductResponseDTO> getProductsByAuthor(String author) {
        Author authorEntity = authorRepository.findByNameContainingAllIgnoringCase(author);
        if (authorEntity == null) {
            throw new ResourceNotFoundException("Author not found with name " + author);
        }
        List<Product> products = productRepository.findByAuthor(authorEntity);
        return products.stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<ProductResponseDTO> getProductsByCathegory(String cathegory) {
        List<Product> products = productRepository.findByCathegory(cathegory);
        return products.stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<ProductResponseDTO> getProductsByTechnic(String technic) {
        List<Product> products = productRepository.findByTechnic(technic);
        return products.stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<ProductResponseDTO> getProductsByCreationDateBetween(LocalDate startDate, LocalDate endDate) {
        List<Product> products = productRepository.findByCreationDateBetween(startDate, endDate);
        return products.stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<ProductResponseDTO> getProductsByPictureState(String pictureState) {
        List<Product> products = productRepository.findByPictureState(pictureState);
        return products.stream()
                .map(this::mapToResponse)
                .toList();
    }

    public ProductResponseDTO patchProduct(Long id, ProductRequestDTO dto) {
        return productRepository.findById(id).map(existingProduct -> {
            if (dto.getProductName() != null) {
                existingProduct.setProductName(dto.getProductName());
            }
            if (dto.getDescription() != null) {
                existingProduct.setDescription(dto.getDescription());
            }
            if (dto.getCathegory() != null) {
                existingProduct.setCathegory(dto.getCathegory());
            }
            if (dto.getAuthorId() != null) {
                Author author = authorRepository.findById(dto.getAuthorId()).orElseThrow(
                        () -> new ResourceNotFoundException("Author not found with id " + dto.getAuthorId()));
                existingProduct.setAuthor(author);
            }
            if (dto.getCreationDate() != null) {
                if (dto.getCreationDate().isAfter(java.time.LocalDate.now())) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Creation date cannot be in the future.");
                }
                existingProduct.setCreationDate(dto.getCreationDate());
            }
            if (dto.getTechnic() != null) {
                existingProduct.setTechnic(dto.getTechnic());
            }
            if (dto.getPictureState() != null) {
                existingProduct.setPictureState(dto.getPictureState());
            }
            Product updated = productRepository.save(existingProduct);
            return mapToResponse(updated);
        }).orElse(null);
    }

    @Override
    public List<ProductResponseDTO> getProductsByOwnerId(Long ownerId) {
        List<Product> products = productRepository.findByOwnerId(ownerId);
        return products.stream()
                .map(this::mapToResponse)
                .toList();
    }
    
}
