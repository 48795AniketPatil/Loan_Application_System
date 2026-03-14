package com.loanapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Loan Application System.
 * Run this class to start the embedded Tomcat server on port 8085.
 *
 * H2 Console: http://localhost:8085/h2-console
 *   JDBC URL : jdbc:h2:mem:loandb
 *   Username : sa
 *   Password : (leave blank)
 */
@SpringBootApplication
public class LoanApplicationSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(LoanApplicationSystemApplication.class, args);
    }
}
