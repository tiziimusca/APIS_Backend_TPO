package com.api.tpo.marketplace.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.api.tpo.marketplace.entity.Favourite;

import jakarta.transaction.Transactional;

@Repository
public interface FavouriteRepository extends JpaRepository<Favourite, Long> {
    List<Favourite> findByUserUserId(Long userId);

    @Transactional
    @Modifying
    @Query("DELETE FROM Favourite f WHERE f.publication.publicationId = :publicationId")
    void deleteByPublication_PublicationId(Long publicationId);
}


