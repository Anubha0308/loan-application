package com.example.LoanApplication.loanService.service;

import com.example.LoanApplication.loanService.dto.LoanCreateReqDTO;
import com.example.LoanApplication.loanService.dto.LoanCreateRespDTO;
import com.example.LoanApplication.loanService.entity.Loan;
import com.example.LoanApplication.loanService.enums.LoanStatus;
import com.example.LoanApplication.loanService.repository.LoanRepository;
import com.example.LoanApplication.userService.api.UserLookUp;
import com.example.LoanApplication.userService.entity.User;
import org.springframework.stereotype.Service;


@Service
public class LoanService {

    private final UserLookUp userLookUp;
    private final LoanRepository loanRepository;
    private final LoanApprovalService loanApprovalService;

    public LoanService(UserLookUp userLookUp, LoanRepository loanRepository, LoanApprovalService loanApprovalService) {
        this.userLookUp = userLookUp;
        this.loanRepository = loanRepository;
        this.loanApprovalService = loanApprovalService;
    }

    public LoanCreateRespDTO requestLoan(LoanCreateReqDTO loanCreateReqDTO) {

        //get the userId from email here
        User user = userLookUp.getUserByEmail(
                loanCreateReqDTO.getUserEmail());

        Loan loan = mapToEntity(loanCreateReqDTO, user);
        Loan loanResp = loanRepository.save(loan);
        return mapToDto(loanResp);
    }

    private Loan mapToEntity(LoanCreateReqDTO request, User user) {
        return Loan.builder()
                .user(user)
                .loanAmount(request.getLoanAmount())
                .interestRate(request.getInterestRate())
                .duration(request.getDuration())
                .loanStatus(LoanStatus.UNDER_REVIEW)
                .build();
    }

    private LoanCreateRespDTO mapToDto(Loan loan) {
        return LoanCreateRespDTO.builder()
                .loanId(loan.getLoanId())
                .loanAmount(loan.getLoanAmount())
                .interestRate(loan.getInterestRate())
                .duration(loan.getDuration())
                .loanStatus(loan.getLoanStatus())
                .date(loan.getDate())
                .updatedDate(loan.getUpdatedDate())
                .build();
    }

    public void reviewLoan(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan with ID " + loanId + " not found."));

            //loanApproval ki responsibility loanApprovalService ki hai
        loanApprovalService.approveLoan(loan);
        loanRepository.save(loan);
    }

    public LoanCreateRespDTO checkLoanStatus(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan with ID " + loanId + " not found."));
        return mapToDto(loan);
    }
}
