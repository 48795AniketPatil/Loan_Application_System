package com.loanapp.service;

import com.loanapp.dto.LoanApplicationRequestDTO;
import com.loanapp.dto.LoanApplicationResponseDTO;
import com.loanapp.dto.LoanReviewRequestDTO;
import com.loanapp.exception.BadRequestException;
import com.loanapp.exception.ResourceNotFoundException;
import com.loanapp.model.*;
import com.loanapp.repository.CustomerRepository;
import com.loanapp.repository.LoanApplicationRepository;
import com.loanapp.repository.LoanTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service layer for Loan Application operations.
 * Handles: apply for loan, approve, reject, view history.
 * All business rules (validations, status transitions) are enforced here.
 */
@Service
@RequiredArgsConstructor
public class LoanApplicationService {

    private final LoanApplicationRepository loanApplicationRepository;
    private final CustomerRepository customerRepository;
    private final LoanTypeRepository loanTypeRepository;

    /**
     * Submits a new loan application.
     * Validates: customer exists, loan type exists, amount within limit.
     * Sets status to PENDING automatically.
     */
    public LoanApplicationResponseDTO applyForLoan(LoanApplicationRequestDTO dto) {

        // Validate customer exists
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + dto.getCustomerId()));

        // Validate loan type exists
        LoanType loanType = loanTypeRepository.findById(dto.getLoanTypeId())
                .orElseThrow(() -> new ResourceNotFoundException("LoanType not found with id: " + dto.getLoanTypeId()));

        // Business rule: amount must not exceed the max allowed for this loan type
        if (dto.getAmountRequested() > loanType.getMaxAmount()) {
            throw new BadRequestException(
                    "Requested amount " + dto.getAmountRequested() +
                    " exceeds maximum allowed " + loanType.getMaxAmount() +
                    " for loan type: " + loanType.getTypeName()
            );
        }

        // Build and save the loan application (status = PENDING via @PrePersist)
        LoanApplication application = LoanApplication.builder()
                .customer(customer)
                .loanType(loanType)
                .amountRequested(dto.getAmountRequested())
                .build();

        LoanApplication saved = loanApplicationRepository.save(application);
        return mapToResponse(saved);
    }

    /**
     * Approves a PENDING loan application.
     * Only PENDING applications can be approved.
     */
    public LoanApplicationResponseDTO approveLoan(Long applicationId, LoanReviewRequestDTO dto) {

        LoanApplication application = getLoanApplicationById(applicationId);

        // Business rule: only PENDING loans can be approved
        if (application.getStatus() != LoanStatus.PENDING) {
            throw new BadRequestException("Only PENDING applications can be approved. Current status: " + application.getStatus());
        }

        application.setStatus(LoanStatus.APPROVED);
        application.setReviewedAt(LocalDateTime.now());
        application.setRemarks(dto.getRemarks());

        return mapToResponse(loanApplicationRepository.save(application));
    }

    /**
     * Rejects a PENDING loan application.
     * Only PENDING applications can be rejected.
     */
    public LoanApplicationResponseDTO rejectLoan(Long applicationId, LoanReviewRequestDTO dto) {

        LoanApplication application = getLoanApplicationById(applicationId);

        // Business rule: only PENDING loans can be rejected
        if (application.getStatus() != LoanStatus.PENDING) {
            throw new BadRequestException("Only PENDING applications can be rejected. Current status: " + application.getStatus());
        }

        application.setStatus(LoanStatus.REJECTED);
        application.setReviewedAt(LocalDateTime.now());
        application.setRemarks(dto.getRemarks());

        return mapToResponse(loanApplicationRepository.save(application));
    }

    /**
     * Returns all loan applications for a specific customer (loan history).
     */
    public List<LoanApplicationResponseDTO> getLoansByCustomer(Long customerId) {

        // Verify customer exists first
        customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + customerId));

        return loanApplicationRepository.findByCustomerId(customerId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Returns all loan applications in the system (for admin/officer view).
     */
    public List<LoanApplicationResponseDTO> getAllApplications() {
        return loanApplicationRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Helper: Fetches a loan application by ID or throws 404.
     */
    public LoanApplication getLoanApplicationById(Long id) {
        return loanApplicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan application not found with id: " + id));
    }

    /**
     * Helper: Maps LoanApplication entity to LoanApplicationResponseDTO.
     */
    private LoanApplicationResponseDTO mapToResponse(LoanApplication app) {
        return LoanApplicationResponseDTO.builder()
                .id(app.getId())
                .customerId(app.getCustomer().getId())
                .customerName(app.getCustomer().getName())
                .loanTypeId(app.getLoanType().getId())
                .loanTypeName(app.getLoanType().getTypeName())
                .amountRequested(app.getAmountRequested())
                .status(app.getStatus())
                .appliedAt(app.getAppliedAt())
                .reviewedAt(app.getReviewedAt())
                .remarks(app.getRemarks())
                .build();
    }
}
