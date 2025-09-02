package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import com.api.tpo.marketplace.entity.dto.ProductRequestDTO;
import com.api.tpo.marketplace.entity.dto.ProductResponseDTO;
import com.api.tpo.marketplace.entity.Product;

public interface ProductService {
    ProductResponseDTO createProduct(ProductRequestDTO product);

    ProductResponseDTO getProductById(Long id);

    List<ProductResponseDTO> getAllProducts();

    ProductResponseDTO updateProduct(Long id, ProductRequestDTO product);

    void deleteProduct(Long id);

    Product getProductEntityById(Long id);
}
