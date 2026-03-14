package com.loanapp.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entity representing types of loans available in the system.
 * Example: Home Loan, Personal Loan, Car Loan.
 * Seeded automatically on application startup via DataSeeder.
 */
@Entity
@Table(name = "loan_types")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // e.g. "Home Loan", "Personal Loan", "Car Loan"
    @Column(name = "type_name", nullable = false, unique = true)
    private String typeName;

    // Annual interest rate in percentage, e.g. 8.5 means 8.5%
    @Column(name = "interest_rate", nullable = false)
    private Double interestRate;

    // Maximum loan amount allowed for this loan type
    @Column(name = "max_amount", nullable = false)
    private Double maxAmount;

    // Loan repayment tenure in months, e.g. 60 = 5 years
    @Column(name = "tenure_months", nullable = false)
    private Integer tenureMonths;
}
