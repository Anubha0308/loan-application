package com.example.LoanApplication.loanService.dto;


import jakarta.validation.constraints.*;
import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LoanCreateReqDTO {

    @NotBlank(message = "User email is required")
    @Email(message = "Please enter a valid email")
    private String userEmail;

    @NotNull(message = "Loan amount is required")
    @DecimalMin("0.0")
    private Double loanAmount;

    @NotNull(message = "Interest rate is required")
    @DecimalMin("0.0")
    private Double interestRate;

    @NotNull(message = "Duration is required")
    @Min(value = 1, message = "Duration must be a positive number")
    private int duration;
}

//let us assume user ki side se userId aaya hai