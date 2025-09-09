package com.api.tpo.marketplace.EntityTest;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.api.tpo.marketplace.entity.Author;

public class AuthorTest {

    @Test
    void testConstructorsAndGettersSetters() {
    LocalDate birthDate = LocalDate.of(1452, 4, 15);
    LocalDate deathDate = LocalDate.of(1519, 5, 2);

    Author author = new Author();
    author.setId(1L);
    author.setName("Leonardo");
    author.setSurname("da Vinci");
    author.setBio("Pintor, inventor y científico del Renacimiento italiano");
    author.setBirthDate(birthDate);
    author.setDeathDate(deathDate);
    author.setNationality("Italiana");
    author.setBirthPlace("Vinci");
    author.setProducts(List.of());

    assertEquals(1L, author.getId());
    assertEquals("Leonardo", author.getName());
    assertEquals("da Vinci", author.getSurname());
    assertEquals("Pintor, inventor y científico del Renacimiento italiano", author.getBio());
    assertEquals(birthDate, author.getBirthDate());
    assertEquals(deathDate, author.getDeathDate());
    assertEquals("Italiana", author.getNationality());
    assertEquals("Vinci", author.getBirthPlace());
    assertNotNull(author.getProducts());
}

    @Test
    void testAllArgsConstructor() {
    Author author = new Author(
            2L,
            "Salvador",
            "Dalí",
            "Pintor surrealista español",
            LocalDate.of(1904, 5, 11),
            LocalDate.of(1989, 1, 23),
            "Española",
            "Figueras",
            List.of()
    );

    assertEquals(2L, author.getId());
    assertEquals("Salvador", author.getName());
    assertEquals("Dalí", author.getSurname());
}
}

