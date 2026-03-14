package com.loanapp.repository;

import com.loanapp.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for Customer entity.
 * Provides CRUD operations via JpaRepository.
 * Spring Data JPA auto-implements this at runtime.
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // Used to check if email already exists during registration
    Optional<Customer> findByEmail(String email);
}
