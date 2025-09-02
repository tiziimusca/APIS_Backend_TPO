package com.api.tpo.marketplace.service.Implementations;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.tpo.marketplace.entity.Author;
import com.api.tpo.marketplace.entity.Product;
import com.api.tpo.marketplace.entity.dto.ProductRequestDTO;
import com.api.tpo.marketplace.entity.dto.ProductResponseDTO;
import com.api.tpo.marketplace.repository.AuthorRepository;
import com.api.tpo.marketplace.repository.ProductRepository;
import com.api.tpo.marketplace.service.Interfaces.ProductService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    @Autowired
    private final ProductRepository productRepository;
    private final AuthorRepository authorRepository;

    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO dto) {
        Product product = new Product();
        product.setProductName(dto.getProductName());
        product.setDescription(dto.getDescription());
        product.setCathegory(dto.getCathegory());
        Author author = authorRepository.findById(dto.getAuthorId()).orElse(null);
        product.setAuthor(author);
        product.setCreationDate(dto.getCreationDate());
        product.setTechnic(dto.getTechnic());
        product.setPictureState("pending");
        return mapToResponse(productRepository.save(product));
    }

    private ProductResponseDTO mapToResponse(Product product) {
        ProductResponseDTO dto = new ProductResponseDTO(); 
        dto.setProductId(product.getProductId());
        dto.setProductName(product.getProductName());  
        dto.setDescription(product.getDescription());
        dto.setCathegory(product.getCathegory());
        dto.setAuthorName(product.getAuthor().getName());
        dto.setCreationDate(product.getCreationDate());
        dto.setTechnic(product.getTechnic());
        dto.setPictureState(product.getPictureState());
        return dto;
    }

    @Override
    public ProductResponseDTO getProductById(Long id) {
        Product product=  productRepository.findById(id).orElse(null);
        return product != null ? mapToResponse(product) : null;
    }

    @Override
    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO product) {
        return productRepository.findById(id).map(existingProduct -> {
            existingProduct.setProductName(product.getProductName());
            existingProduct.setDescription(product.getDescription());
            existingProduct.setCathegory(product.getCathegory());
            Author author = authorRepository.findById(product.getAuthorId()).orElse(null);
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

}
