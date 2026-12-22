package com.example.loan_service.service;

import com.example.loan_service.entity.Loan;
import com.example.loan_service.enums.LoanStatus;
import lombok.*;
import org.springframework.stereotype.Service;

@Service
public class LoanApprovalService {

    public void approveLoan(Loan loan) {
        loan.setLoanStatus(LoanStatus.APPROVED);
    }
    //what logic should i write here

}
