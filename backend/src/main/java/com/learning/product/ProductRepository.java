package com.learning.product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.persistence.LockModeType;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Câu truy vấn tìm kiếm sản phẩm theo tên (Có phân trang)
    @Query("SELECT p FROM Product p WHERE p.active = true AND p.category.active = true " +
            "AND LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Product> searchActiveByName(@Param("keyword") String keyword, Pageable pageable);

    Page<Product> findByCategoryIdAndActiveTrueAndCategoryActiveTrue(Long categoryId, Pageable pageable);

    @EntityGraph(attributePaths = "category")
    Page<Product> findAllByActiveTrueAndCategoryActiveTrue(Pageable pageable);

    @EntityGraph(attributePaths = "category")
    Optional<Product> findByIdAndActiveTrueAndCategoryActiveTrue(Long id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT p FROM Product p WHERE p.id = :id")
    Optional<Product> findByIdForUpdate(@Param("id") Long id);

    /**
     * Khóa toàn bộ sản phẩm theo thứ tự ID cố định. Thứ tự cố định làm giảm
     * nguy cơ deadlock khi hai đơn hàng cùng mua nhiều sản phẩm khác nhau.
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT p FROM Product p WHERE p.id IN :ids ORDER BY p.id")
    List<Product> findAllByIdForUpdate(@Param("ids") Collection<Long> ids);
}
