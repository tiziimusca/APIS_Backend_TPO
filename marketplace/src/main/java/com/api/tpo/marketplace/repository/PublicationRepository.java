package com.api.tpo.marketplace.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.api.tpo.marketplace.entity.Publication;

@Repository
public interface PublicationRepository extends JpaRepository<Publication, Long> {
    // Custom query methods can be defined here
    List<Publication> findByStateTrue();

    List<Publication> findByPublicationType(String publicationType);

    List<Publication> findByPriceBetween(Double minPrice, Double maxPrice);

    List<Publication> findByDiscount(int discount);

  //  @Query("SELECT p.product.inventory.user.userId FROM Publication p WHERE p.id = :publicationId")
   // Long findOwnerIdByPublicationId(@Param("publicationId") Long publicationId);

}