package com.learning.customer;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByUserId(Long userId);
    boolean existsByEmail(String email);
    List<Customer> findAllByActiveTrueOrderByFullNameAsc();
    Optional<Customer> findByIdAndActiveTrue(Long id);
}
