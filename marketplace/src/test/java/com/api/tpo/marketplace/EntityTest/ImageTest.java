package com.api.tpo.marketplace.EntityTest;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import com.api.tpo.marketplace.entity.Image;
import com.api.tpo.marketplace.entity.Product;

class ImageTest {

    @Test
    void testConstructorsAndGettersSetters() {
        Product product = new Product();
        product.setProductId(1L);

        Image img = new Image();
        img.setImageId(10L);
        img.setImageUrl("https://upload.wikimedia.org/wikipedia/commons/7/73/Leonardo_da_Vinci_-_Mona_Lisa_%28Louvre%2C_Paris%29.jpg");
        img.setProduct(product);

        assertEquals(10L, img.getImageId());
        assertEquals("https://upload.wikimedia.org/wikipedia/commons/7/73/Leonardo_da_Vinci_-_Mona_Lisa_%28Louvre%2C_Paris%29.jpg", img.getImageUrl());
        assertEquals(product, img.getProduct());
    }

    @Test
    void testAllArgsConstructor() {
        Product product = new Product();
        Image img = new Image(20L, "https://upload.wikimedia.org/wikipedia/commons/7/73/Leonardo_da_Vinci_-_Mona_Lisa_%28Louvre%2C_Paris%29.jpg", product);

        assertEquals("https://upload.wikimedia.org/wikipedia/commons/7/73/Leonardo_da_Vinci_-_Mona_Lisa_%28Louvre%2C_Paris%29.jpg", img.getImageUrl());
    }
}
