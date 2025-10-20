package com.api.tpo.marketplace.service.Interfaces;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.api.tpo.marketplace.entity.Product;
import com.api.tpo.marketplace.entity.dto.ProductRequestDTO;
import com.api.tpo.marketplace.entity.dto.ProductResponseDTO;

public interface ProductService {
    ProductResponseDTO createProduct(ProductRequestDTO product);

    ProductResponseDTO getProductById(Long id);

    Page<ProductResponseDTO> getAllProducts(Pageable pageable);

    ProductResponseDTO updateProduct(Long id, ProductRequestDTO product);

    void deleteProduct(Long id);

    Product getProductEntityById(Long id);

    List<ProductResponseDTO> getProductsByName(String productName);

    List<ProductResponseDTO> getProductsByDescription(String description);

    List<ProductResponseDTO> getProductsByAuthor(String author);

    List<ProductResponseDTO> getProductsByCathegory(String cathegory);

    List<ProductResponseDTO> getProductsByTechnic(String technic);

    List<ProductResponseDTO> getProductsByCreationDateBetween(LocalDate startDate, LocalDate endDate);

    List<ProductResponseDTO> getProductsByPictureState(String pictureState);

    ProductResponseDTO patchProduct(Long id, ProductRequestDTO dto);

    List<ProductResponseDTO> getProductsByOwnerId(Long ownerId);
}
