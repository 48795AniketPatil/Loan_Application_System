package com.loanapp.model;

/**
 * Enum representing the lifecycle status of a loan application.
 *
 * PENDING  -> Application submitted, awaiting officer review
 * APPROVED -> Loan officer approved the application
 * REJECTED -> Loan officer rejected the application
 */
public enum LoanStatus {
    PENDING,
    APPROVED,
    REJECTED
}
