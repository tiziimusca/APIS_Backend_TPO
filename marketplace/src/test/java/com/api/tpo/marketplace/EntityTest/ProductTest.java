package com.api.tpo.marketplace.EntityTest;

import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;

import com.api.tpo.marketplace.entity.Author;
import com.api.tpo.marketplace.entity.Product;

class ProductTest {

    @Test
    void testConstructorsAndGettersSetters() {
        Author daVinci = new Author();
        daVinci.setName("Leonardo");
        daVinci.setSurname("da Vinci");

        Product monaLisa = new Product();
        monaLisa.setProductId(1L);
        monaLisa.setProductName("La Gioconda");
        monaLisa.setDescription("Retrato famoso de Leonardo da Vinci");
        monaLisa.setCathegory("Pintura");
        monaLisa.setAuthor(daVinci);
        monaLisa.setCreationDate(LocalDate.of(1503, 1, 1));
        monaLisa.setTechnic("Óleo sobre tabla");
        monaLisa.setPictureState("restaurado");
        monaLisa.setInventories(List.of());
        monaLisa.setImages(List.of());
        monaLisa.setPublications(List.of());

        assertEquals("La Gioconda", monaLisa.getProductName());
        assertEquals("Pintura", monaLisa.getCathegory());
        assertEquals(daVinci, monaLisa.getAuthor());
        assertEquals("Óleo sobre tabla", monaLisa.getTechnic());
        assertEquals("restaurado", monaLisa.getPictureState());
    }

    @Test
    void testAllArgsConstructor() {
        Author dali = new Author();
        dali.setName("Salvador");
        dali.setSurname("Dalí");

        Product relojes = new Product(
                2L,
                "La persistencia de la memoria",
                "Obra surrealista de Dalí con relojes derretidos",
                "Pintura",
                dali,
                LocalDate.of(1931, 1, 1),
                "Óleo sobre lienzo",
                "exhibido",
                List.of(),
                List.of(),
                List.of(),
                null
        );

        assertEquals("La persistencia de la memoria", relojes.getProductName());
        assertEquals("Óleo sobre lienzo", relojes.getTechnic());
        assertEquals("exhibido", relojes.getPictureState());
    }
}

