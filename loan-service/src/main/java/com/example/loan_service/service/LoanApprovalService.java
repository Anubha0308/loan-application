package com.example.LoanApplication.loanService.service;

import com.example.LoanApplication.loanService.entity.Loan;
import com.example.LoanApplication.loanService.enums.LoanStatus;
import lombok.*;
import org.springframework.stereotype.Service;

@Service
public class LoanApprovalService {

    public void approveLoan(Loan loan) {
        loan.setLoanStatus(LoanStatus.APPROVED);
    }
    //what logic should i write here

}
