package com.example.loan_service.controller;

import com.example.loan_service.dto.ApiResponse;
import com.example.loan_service.dto.LoanCreateReqDTO;
import com.example.loan_service.dto.LoanCreateRespDTO;
import com.example.loan_service.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping("/request-loan")
    public ApiResponse<LoanCreateRespDTO> availLoan(
            @Valid @RequestBody LoanCreateReqDTO loanCreateReqDTO) {

        LoanCreateRespDTO loanAvailed = loanService.requestLoan(loanCreateReqDTO);
        return ApiResponse.<LoanCreateRespDTO>builder()
                .success(true)
                .message("Loan request successful")
                .data(loanAvailed)
                .build();

    }

    @PatchMapping("/review-loan/{loanId}")
    public ApiResponse<String> reviewLoan(@PathVariable Long loanId) {
        loanService.reviewLoan(loanId);
        return ApiResponse.<String>builder()
                .success(true)
                .message("Loan reviewed successfully")
                .data("Loan with ID " + loanId + " has been reviewed.")
                .build();
    }

    @GetMapping("/check-loan-status/{loanId}")
    public ApiResponse<LoanCreateRespDTO> checkLoanStatus(@PathVariable Long loanId) {
        LoanCreateRespDTO loanStatus = loanService.checkLoanStatus(loanId);
        return ApiResponse.<LoanCreateRespDTO>builder()
                .success(true)
                .message("Loan status retrieval successful")
                .data(loanStatus)
                .build();
    }
}
