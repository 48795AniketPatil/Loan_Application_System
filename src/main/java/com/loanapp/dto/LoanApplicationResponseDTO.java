package com.loanapp.dto;

import com.loanapp.model.LoanStatus;
import lombok.*;

import java.time.LocalDateTime;

/**
 * DTO for outgoing loan application data in API responses.
 * Flattens nested Customer and LoanType objects into readable fields.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanApplicationResponseDTO {

    private Long id;
    private Long customerId;
    private String customerName;
    private Long loanTypeId;
    private String loanTypeName;
    private Double amountRequested;
    private LoanStatus status;
    private LocalDateTime appliedAt;
    private LocalDateTime reviewedAt;
    private String remarks;
}
