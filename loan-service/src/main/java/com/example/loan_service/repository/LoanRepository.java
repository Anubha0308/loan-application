package com.example.LoanApplication.loanService.repository;

import com.example.LoanApplication.loanService.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan, Long> {
}
