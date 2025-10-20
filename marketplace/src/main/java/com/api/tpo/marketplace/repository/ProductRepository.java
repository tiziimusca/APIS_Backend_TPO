package com.api.tpo.marketplace.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.api.tpo.marketplace.entity.Author;
import com.api.tpo.marketplace.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

   @Query("""
         SELECT p FROM Product p
         WHERE LOWER(p.productName) LIKE LOWER(CONCAT('%', :name, '%'))
            OR LOWER(:name) LIKE LOWER(CONCAT('%', p.productName, '%'))
         """)
   List<Product> searchByName(@Param("name") String name);

   @Query("""
         SELECT p FROM Product p
         WHERE LOWER(p.description) LIKE LOWER(CONCAT('%', :description, '%'))
            OR LOWER(:description) LIKE LOWER(CONCAT('%', p.description, '%'))
         """)
   List<Product> searchByDescription(@Param("description") String description);

   List<Product> findByAuthor(Author author);

   List<Product> findByCathegory(String cathegory);

   List<Product> findByTechnic(String technic);

   List<Product> findByCreationDateBetween(LocalDate startDate, LocalDate endDate);

   List<Product> findByPictureState(String pictureState);

   @Query("""
      SELECT p FROM Product p
      WHERE p.id IN (
         SELECT inv.product.id FROM Inventory inv
         WHERE inv.user.id = :ownerId
      )
      """)
   List<Product> findByOwnerId(@Param("ownerId") Long ownerId);


   

}
