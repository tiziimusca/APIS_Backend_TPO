package com.api.tpo.marketplace.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.api.tpo.marketplace.entity.Publication;

@Repository
public interface PublicationRepository extends JpaRepository<Publication, Long> {
  List<Publication> findByStateTrue();

  List<Publication> findByPublicationType(String publicationType);

  List<Publication> findByPriceBetween(Double minPrice, Double maxPrice);

  List<Publication> findByDiscount(int discount);

  // @Query("SELECT p.product.inventory.user.userId FROM Publication p WHERE p.id
  // = :publicationId")
  // Long findOwnerIdByPublicationId(@Param("publicationId") Long publicationId);
  List<Publication> findByProductProductId(Long productId);

  @Query("SELECT pub FROM Publication pub " +
      "JOIN pub.product prod " +
      "JOIN Inventory inv ON inv.product.id = prod.id " +
      "WHERE inv.user.id = :userId")
  List<Publication> findByUserIdFromInventory(@Param("userId") Long userId);

  @Query("SELECT p FROM Publication p " +
       "WHERE (:publicationType IS NULL OR p.publicationType IN :publicationType) " +
       "AND (:maxPrice IS NULL OR p.price <= :maxPrice) " +
       "AND (:hasDiscount IS NULL OR ( :hasDiscount = TRUE AND p.discount > 0 )) " + 
       "AND p.state = TRUE") 
  Page<Publication> findByFilters(@Param("publicationType") List<String> publicationType,
                                @Param("maxPrice") Double maxPrice,
                                @Param("hasDiscount") Boolean hasDiscount,
                                org.springframework.data.domain.Pageable pageable);
}