package com.example.loan_service.entity;

import com.example.loan_service.enums.LoanStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name ="loans-micro")
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loanId;

    private Long userId;

    private Double loanAmount;//this should be non-negative
    private Double interestRate;//this should be non-negative
    private int duration;
    private Double totalAmount;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private LoanStatus loanStatus = LoanStatus.UNDER_REVIEW;
    private LocalDate date;
    private LocalDate updatedDate;

    //when the loan is first created the status should be under_review
    @PrePersist
    public void onCreate() {
        this.date = LocalDate.now();
        this.updatedDate = LocalDate.now();
    }
    @PreUpdate
    public void onUpdate() {
        this.updatedDate = LocalDate.now();
    }

}


