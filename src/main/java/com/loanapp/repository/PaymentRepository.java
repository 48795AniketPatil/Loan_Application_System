package com.loanapp.repository;

import com.loanapp.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Payment entity.
 * Used to retrieve all payments made against a specific loan.
 */
@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    // Fetch all payments for a given loan application ID
    List<Payment> findByLoanApplicationId(Long loanApplicationId);
}
