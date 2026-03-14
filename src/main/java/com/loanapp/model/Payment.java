package com.loanapp.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Entity representing a Payment made against an approved LoanApplication.
 * Multiple payments can be made for a single loan (installments).
 * Maps to the 'payments' table.
 */
@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many payments can belong to one loan application
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "loan_application_id", nullable = false)
    private LoanApplication loanApplication;

    // Amount paid in this transaction
    @Column(name = "amount_paid", nullable = false)
    private Double amountPaid;

    // Timestamp of when the payment was made
    @Column(name = "paid_at")
    private LocalDateTime paidAt;

    // e.g. "UPI", "NEFT", "CASH", "CARD"
    @Column(name = "payment_mode")
    private String paymentMode;

    // Automatically set payment timestamp before saving
    @PrePersist
    public void prePersist() {
        this.paidAt = LocalDateTime.now();
    }
}
