package com.example.LoanApplication.loanService.dto;

import com.example.LoanApplication.loanService.enums.LoanStatus;
import lombok.*;

import java.time.LocalDate;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LoanCreateRespDTO {

    private Long loanId;
    private Double loanAmount;
    private Double interestRate;
    private int duration;
    private Double totalAmount;
    private LoanStatus loanStatus;
    private LocalDate date;
    private LocalDate updatedDate;
}
