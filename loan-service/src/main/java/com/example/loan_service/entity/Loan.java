package com.example.LoanApplication.loanService.entity;

import com.example.LoanApplication.loanService.enums.LoanStatus;
import com.example.LoanApplication.userService.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name ="loans")
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loanId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "userId", nullable = false)
    private User user;

    private Double loanAmount;//this should be non-negative
    private Double interestRate;//this should be non-negative
    private int duration;
    private Double totalAmount;

    @Builder.Default
    private LoanStatus loanStatus = LoanStatus.UNDER_REVIEW;
    private LocalDate date;
    private LocalDate updatedDate;

    //when the loan is first created the status should be pending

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


