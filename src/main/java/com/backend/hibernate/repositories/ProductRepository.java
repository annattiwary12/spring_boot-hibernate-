package com.backend.hibernate.repositories;

import com.backend.hibernate.entities.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

    List<ProductEntity> findByTitle(String title);

    List<ProductEntity> findByCreatedAt(LocalDateTime createdAt);

    List<ProductEntity> findByQuantityAndPrice(int quantity, BigDecimal price);

    List<ProductEntity> findByQuantityGreaterThanAndPrice(int quantity, BigDecimal price);

    List<ProductEntity> findByQuantityGreaterThanOrPriceLessThan(int quantity, BigDecimal price);

    List<ProductEntity> findByTitleContains(String title);

    Page<ProductEntity> findByTitleContainingIgnoreCase(
            String title,
            Pageable pageable
    );

    Optional<ProductEntity> findByTitleAndPrice(String title, BigDecimal price);

    @Query("""
           SELECT e FROM ProductEntity e
           WHERE e.title = ?1 AND e.price = ?2
           """)
    Optional<ProductEntity> findByTitleAndPriceCustom(
            String title,
            BigDecimal price
    );

    List<ProductEntity> findByTitleOrderByPrice(String title);

    List<ProductEntity> findByOrderByPrice();

    List<ProductEntity> findAll(Sort sort);
}
