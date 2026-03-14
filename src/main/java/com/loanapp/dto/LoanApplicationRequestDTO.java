package com.loanapp.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

/**
 * DTO for incoming loan application requests.
 * Customer provides their ID, loan type, and desired amount.
 */
@Getter
@Setter
public class LoanApplicationRequestDTO {

    @NotNull(message = "Customer ID is required")
    private Long customerId;

    @NotNull(message = "Loan Type ID is required")
    private Long loanTypeId;

    @NotNull(message = "Amount is required")
    @Min(value = 1000, message = "Minimum loan amount is 1000")
    private Double amountRequested;
}
