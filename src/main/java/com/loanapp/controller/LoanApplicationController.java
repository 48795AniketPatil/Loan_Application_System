package com.loanapp.controller;

import com.loanapp.dto.LoanApplicationRequestDTO;
import com.loanapp.dto.LoanApplicationResponseDTO;
import com.loanapp.dto.LoanReviewRequestDTO;
import com.loanapp.service.LoanApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Loan Application API endpoints.
 * Handles: apply, approve, reject, view history, view all applications.
 * All logic is delegated to LoanApplicationService.
 *
 * Base URL: /api/loans
 */
@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanApplicationController {

    private final LoanApplicationService loanApplicationService;

    /**
     * POST /api/loans/apply
     * Submits a new loan application with status PENDING.
     *
     * Request Body: { customerId, loanTypeId, amountRequested }
     * Response: 201 Created with loan application details
     */
    @PostMapping("/apply")
    public ResponseEntity<LoanApplicationResponseDTO> applyForLoan(@Valid @RequestBody LoanApplicationRequestDTO dto) {
        LoanApplicationResponseDTO response = loanApplicationService.applyForLoan(dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * PUT /api/loans/{id}/approve
     * Approves a PENDING loan application.
     *
     * Request Body: { remarks } (optional)
     * Response: 200 OK with updated application (status = APPROVED)
     */
    @PutMapping("/{id}/approve")
    public ResponseEntity<LoanApplicationResponseDTO> approveLoan(
            @PathVariable Long id,
            @RequestBody(required = false) LoanReviewRequestDTO dto) {

        // Allow empty body — remarks are optional
        if (dto == null) dto = new LoanReviewRequestDTO();

        LoanApplicationResponseDTO response = loanApplicationService.approveLoan(id, dto);
        return ResponseEntity.ok(response);
    }

    /**
     * PUT /api/loans/{id}/reject
     * Rejects a PENDING loan application.
     *
     * Request Body: { remarks } (optional)
     * Response: 200 OK with updated application (status = REJECTED)
     */
    @PutMapping("/{id}/reject")
    public ResponseEntity<LoanApplicationResponseDTO> rejectLoan(
            @PathVariable Long id,
            @RequestBody(required = false) LoanReviewRequestDTO dto) {

        if (dto == null) dto = new LoanReviewRequestDTO();

        LoanApplicationResponseDTO response = loanApplicationService.rejectLoan(id, dto);
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/loans/customer/{customerId}
     * Returns all loan applications submitted by a specific customer (loan history).
     *
     * Response: 200 OK with list of applications
     */
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<LoanApplicationResponseDTO>> getLoansByCustomer(@PathVariable Long customerId) {
        List<LoanApplicationResponseDTO> response = loanApplicationService.getLoansByCustomer(customerId);
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/loans/all
     * Returns all loan applications in the system.
     * Used by loan officer / admin to see all pending/approved/rejected loans.
     *
     * Response: 200 OK with full list
     */
    @GetMapping("/all")
    public ResponseEntity<List<LoanApplicationResponseDTO>> getAllApplications() {
        List<LoanApplicationResponseDTO> response = loanApplicationService.getAllApplications();
        return ResponseEntity.ok(response);
    }
}
