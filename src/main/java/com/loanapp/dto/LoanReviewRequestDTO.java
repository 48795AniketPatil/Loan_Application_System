package com.loanapp.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * DTO for loan approval or rejection requests.
 * Loan Officer provides optional remarks when reviewing an application.
 */
@Getter
@Setter
public class LoanReviewRequestDTO {

    // Optional remarks from the loan officer (reason for approval or rejection)
    private String remarks;
}
