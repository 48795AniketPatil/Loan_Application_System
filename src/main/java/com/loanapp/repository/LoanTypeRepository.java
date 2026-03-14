package com.loanapp.repository;

import com.loanapp.model.LoanType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for LoanType entity.
 * Used to fetch available loan types (seeded on startup).
 */
@Repository
public interface LoanTypeRepository extends JpaRepository<LoanType, Long> {
}
