package com.loanapp.controller;

import com.loanapp.dto.PaymentRequestDTO;
import com.loanapp.dto.PaymentResponseDTO;
import com.loanapp.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Payment API endpoints.
 * Handles: making a payment, viewing payment history for a loan.
 * All logic is delegated to PaymentService.
 *
 * Base URL: /api/payments
 */
@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    /**
     * POST /api/payments/pay
     * Records a payment made against an APPROVED loan application.
     *
     * Request Body: { loanApplicationId, amountPaid, paymentMode }
     * Response: 201 Created with payment details and total paid so far
     */
    @PostMapping("/pay")
    public ResponseEntity<PaymentResponseDTO> makePayment(@Valid @RequestBody PaymentRequestDTO dto) {
        PaymentResponseDTO response = paymentService.makePayment(dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * GET /api/payments/loan/{loanApplicationId}
     * Returns all payments made for a specific loan application.
     *
     * Response: 200 OK with list of payments and running totals
     */
    @GetMapping("/loan/{loanApplicationId}")
    public ResponseEntity<List<PaymentResponseDTO>> getPaymentsByLoan(@PathVariable Long loanApplicationId) {
        List<PaymentResponseDTO> response = paymentService.getPaymentsByLoan(loanApplicationId);
        return ResponseEntity.ok(response);
    }
}
