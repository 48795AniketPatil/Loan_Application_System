package com.loanapp.service;

import com.loanapp.dto.PaymentRequestDTO;
import com.loanapp.dto.PaymentResponseDTO;
import com.loanapp.exception.BadRequestException;
import com.loanapp.exception.ResourceNotFoundException;
import com.loanapp.model.LoanApplication;
import com.loanapp.model.LoanStatus;
import com.loanapp.model.Payment;
import com.loanapp.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service layer for Payment operations.
 * Handles: making a payment, viewing payment history for a loan.
 * Enforces rule: payments only allowed on APPROVED loans.
 */
@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final LoanApplicationService loanApplicationService; // reuse loan lookup logic

    /**
     * Records a payment made by a customer against an approved loan.
     * Business rule: loan must be in APPROVED status to accept payments.
     */
    public PaymentResponseDTO makePayment(PaymentRequestDTO dto) {

        // Fetch the loan application (throws 404 if not found)
        LoanApplication loanApplication = loanApplicationService.getLoanApplicationById(dto.getLoanApplicationId());

        // Business rule: only APPROVED loans can receive payments
        if (loanApplication.getStatus() != LoanStatus.APPROVED) {
            throw new BadRequestException(
                    "Payments can only be made on APPROVED loans. Current status: " + loanApplication.getStatus()
            );
        }

        // Build and save the payment record
        Payment payment = Payment.builder()
                .loanApplication(loanApplication)
                .amountPaid(dto.getAmountPaid())
                .paymentMode(dto.getPaymentMode())
                .build();

        Payment saved = paymentRepository.save(payment);

        // Calculate total paid so far for this loan
        Double totalPaid = calculateTotalPaid(loanApplication.getId());

        return mapToResponse(saved, totalPaid);
    }

    /**
     * Returns all payments made against a specific loan application.
     * Useful for viewing repayment history.
     */
    public List<PaymentResponseDTO> getPaymentsByLoan(Long loanApplicationId) {

        // Validate loan exists first
        LoanApplication loanApplication = loanApplicationService.getLoanApplicationById(loanApplicationId);

        List<Payment> payments = paymentRepository.findByLoanApplicationId(loanApplicationId);

        if (payments.isEmpty()) {
            throw new ResourceNotFoundException("No payments found for loan application id: " + loanApplicationId);
        }

        Double totalPaid = calculateTotalPaid(loanApplicationId);

        return payments.stream()
                .map(payment -> mapToResponse(payment, totalPaid))
                .collect(Collectors.toList());
    }

    /**
     * Helper: Sums all payments made for a given loan application.
     */
    private Double calculateTotalPaid(Long loanApplicationId) {
        return paymentRepository.findByLoanApplicationId(loanApplicationId)
                .stream()
                .mapToDouble(Payment::getAmountPaid)
                .sum();
    }

    /**
     * Helper: Maps Payment entity to PaymentResponseDTO.
     */
    private PaymentResponseDTO mapToResponse(Payment payment, Double totalPaid) {
        return PaymentResponseDTO.builder()
                .id(payment.getId())
                .loanApplicationId(payment.getLoanApplication().getId())
                .amountPaid(payment.getAmountPaid())
                .paymentMode(payment.getPaymentMode())
                .paidAt(payment.getPaidAt())
                .totalPaidSoFar(totalPaid)
                .build();
    }
}
