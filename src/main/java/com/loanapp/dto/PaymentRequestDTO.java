package com.loanapp.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

/**
 * DTO for incoming payment requests.
 * Customer provides the loan ID, amount to pay, and payment mode.
 */
@Getter
@Setter
public class PaymentRequestDTO {

    @NotNull(message = "Loan Application ID is required")
    private Long loanApplicationId;

    @NotNull(message = "Amount is required")
    @Min(value = 1, message = "Payment amount must be at least 1")
    private Double amountPaid;

    @NotBlank(message = "Payment mode is required (e.g. UPI, NEFT, CASH, CARD)")
    private String paymentMode;
}
