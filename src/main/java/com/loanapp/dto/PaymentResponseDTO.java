package com.loanapp.dto;

import lombok.*;

import java.time.LocalDateTime;

/**
 * DTO for outgoing payment data in API responses.
 * Shows payment details along with the total amount paid so far on the loan.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentResponseDTO {

    private Long id;
    private Long loanApplicationId;
    private Double amountPaid;
    private String paymentMode;
    private LocalDateTime paidAt;

    // Running total of all payments made on this loan so far
    private Double totalPaidSoFar;
}
