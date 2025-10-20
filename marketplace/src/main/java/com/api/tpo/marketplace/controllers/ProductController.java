package com.api.tpo.marketplace.controllers;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.api.tpo.marketplace.controllers.config.JwtService;
import com.api.tpo.marketplace.entity.dto.ProductRequestDTO;
import com.api.tpo.marketplace.entity.dto.ProductResponseDTO;
import com.api.tpo.marketplace.entity.dto.UserRequestDTO;
import com.api.tpo.marketplace.entity.dto.UserResponseDTO;
import com.api.tpo.marketplace.service.Interfaces.InventoryService;
import com.api.tpo.marketplace.service.Interfaces.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    @Autowired
    private final ProductService productService;

    @Autowired
    private final InventoryService inventoryService;

    @Autowired
    private final JwtService jwtService;

    @PostMapping
    public ResponseEntity<ProductResponseDTO> createProduct(@RequestBody ProductRequestDTO dto) {
        ProductResponseDTO producto = productService.createProduct(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(producto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable Long id) {

        ProductResponseDTO dto = productService.getProductById(id);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<Page<ProductResponseDTO>> getAllProducts(Pageable pageable) {
        return ResponseEntity.ok(productService.getAllProducts(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> updateProduct(@PathVariable Long id,
            @RequestBody ProductRequestDTO producto,
            @RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);
        if (!roleFromToken.equals("CRITIC") && !roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        ProductResponseDTO updated = productService.updateProduct(id, producto);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id,
            @RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);

        if (!roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/{productName}")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByName(@PathVariable String productName) {
        List<ProductResponseDTO> products = productService.getProductsByName(productName);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/search/description/{description}")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByDescription(@PathVariable String description) {
        List<ProductResponseDTO> products = productService.getProductsByDescription(description);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/search/author/{authorName}")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByAuthor(@PathVariable String authorName) {
        List<ProductResponseDTO> products = productService.getProductsByAuthor(authorName);
        if (products.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(products);
    }

    @GetMapping("/search/cathegory/{cathegory}")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByCathegory(@PathVariable String cathegory) {
        List<ProductResponseDTO> products = productService.getProductsByCathegory(cathegory);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/search/technic/{technic}")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByTechnic(@PathVariable String technic) {
        List<ProductResponseDTO> products = productService.getProductsByTechnic(technic);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/search/creationDate")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByCreationDate(@RequestParam String startDate,
            @RequestParam String endDate) {
        List<ProductResponseDTO> products = productService.getProductsByCreationDateBetween(LocalDate.parse(startDate),
                LocalDate.parse(endDate));
        return ResponseEntity.ok(products);
    }

    @GetMapping("/search/pictureState/{pictureState}")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByPictureState(@PathVariable String pictureState) {
        List<ProductResponseDTO> products = productService.getProductsByPictureState(pictureState);
        return ResponseEntity.ok(products);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> patchProduct(
            @PathVariable Long id,
            @RequestBody ProductRequestDTO dto,
            @RequestHeader("Authorization") String token) {

        ProductResponseDTO patched = productService.patchProduct(id, dto);
        if (patched != null) {
            return ResponseEntity.ok(patched);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByOwnerId(@PathVariable Long ownerId) {
        List<ProductResponseDTO> products = productService.getProductsByOwnerId(ownerId);
        return ResponseEntity.ok(products);
    }
}
