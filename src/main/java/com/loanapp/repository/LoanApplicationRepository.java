package com.loanapp.repository;

import com.loanapp.model.LoanApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for LoanApplication entity.
 * Provides custom query methods in addition to standard CRUD.
 */
@Repository
public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Long> {

    // Fetch all loan applications for a specific customer (loan history)
    List<LoanApplication> findByCustomerId(Long customerId);
}
