package com.loanapp;

import com.loanapp.model.LoanType;
import com.loanapp.repository.LoanTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * DataSeeder runs automatically on application startup.
 * Seeds the LoanType table with default loan types.
 *
 * Since H2 is in-memory (create-drop), this data is wiped on shutdown.
 * The seeder ensures LoanTypes are always available when the app starts.
 */
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final LoanTypeRepository loanTypeRepository;

    @Override
    public void run(String... args) {

        // Only seed if table is empty (prevents duplicate entries on restart)
        if (loanTypeRepository.count() == 0) {

            loanTypeRepository.save(LoanType.builder()
                    .typeName("Home Loan")
                    .interestRate(8.5)
                    .maxAmount(5000000.0)   // Max 50 Lakhs
                    .tenureMonths(240)       // 20 years
                    .build());

            loanTypeRepository.save(LoanType.builder()
                    .typeName("Personal Loan")
                    .interestRate(12.0)
                    .maxAmount(500000.0)     // Max 5 Lakhs
                    .tenureMonths(60)         // 5 years
                    .build());

            loanTypeRepository.save(LoanType.builder()
                    .typeName("Car Loan")
                    .interestRate(9.0)
                    .maxAmount(1500000.0)    // Max 15 Lakhs
                    .tenureMonths(84)         // 7 years
                    .build());

            System.out.println("✅ DataSeeder: 3 LoanTypes seeded successfully.");
        } else {
            System.out.println("ℹ️ DataSeeder: LoanTypes already exist, skipping seed.");
        }
    }
}
