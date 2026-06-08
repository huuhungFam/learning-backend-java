package com.learning.product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {
    
    @Query("SELECT p FROM Product p JOIN FETCH p.category WHERE p.name ILIKE %:keyword%")
    Page<Product> searchByName(@Param("keyword") String keyword, Pageable pageable);
    
    Page<Product> findAllBy(Pageable pageable);
}
