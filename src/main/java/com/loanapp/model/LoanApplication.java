package com.loanapp.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Entity representing a Loan Application submitted by a Customer.
 * Links a Customer to a LoanType with an amount and tracks approval status.
 * Maps to the 'loan_applications' table.
 */
@Entity
@Table(name = "loan_applications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many loan applications can belong to one customer
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    // Many loan applications can be of one loan type
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "loan_type_id", nullable = false)
    private LoanType loanType;

    // Amount the customer is requesting
    @Column(name = "amount_requested", nullable = false)
    private Double amountRequested;

    // Current status: PENDING -> APPROVED or REJECTED
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LoanStatus status;

    // Timestamp when application was submitted
    @Column(name = "applied_at")
    private LocalDateTime appliedAt;

    // Timestamp when officer reviewed (approved/rejected)
    @Column(name = "reviewed_at")
    private LocalDateTime reviewedAt;

    // Officer's remarks on approval or rejection
    @Column(name = "remarks")
    private String remarks;

    // Set default values before first save
    @PrePersist
    public void prePersist() {
        this.appliedAt = LocalDateTime.now();
        this.status = LoanStatus.PENDING;
    }
}
