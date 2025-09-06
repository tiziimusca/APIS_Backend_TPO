package com.api.tpo.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.tpo.marketplace.entity.Author;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
    // Repository methods for Author entity

    Author findByNameContainingAllIgnoringCase(String name);
}
