package com.example.loan_service.service;

import com.example.loan_service.dto.LoanCreateReqDTO;
import com.example.loan_service.dto.LoanCreateRespDTO;
import com.example.loan_service.entity.Loan;
import com.example.loan_service.enums.LoanStatus;
import com.example.loan_service.event.LoanStatusChangedEvent;
import com.example.loan_service.integration.user.UserClient;
import com.example.loan_service.integration.user.UserResponseDTO;
import com.example.loan_service.kafka.LoanEventProducer;
import com.example.loan_service.repository.LoanRepository;
import org.springframework.stereotype.Service;


@Service
public class LoanService {

    private final UserClient userClient;
    private final LoanRepository loanRepository;
    private final LoanApprovalService loanApprovalService;
    private final LoanEventProducer loanEventProducer;

    public LoanService(UserClient userClient, LoanRepository loanRepository, LoanApprovalService loanApprovalService, LoanEventProducer loanEventProducer) {
        this.userClient = userClient;
        this.loanRepository = loanRepository;
        this.loanApprovalService = loanApprovalService;
        this.loanEventProducer = loanEventProducer;
    }

    public LoanCreateRespDTO requestLoan(LoanCreateReqDTO loanCreateReqDTO) {
        UserResponseDTO user = userClient.getUserByEmail(loanCreateReqDTO.getUserEmail());
        if (user.getUserId() == null) {
            throw new IllegalStateException("User service response did not include a user ID.");
        }
        Loan loan = mapToEntity(loanCreateReqDTO, user.getUserId());
        Loan loanResp = loanRepository.save(loan);
        return mapToDto(loanResp);
    }

    private Loan mapToEntity(LoanCreateReqDTO request, Long userId) {
        return Loan.builder()
                .userId(userId)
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

    private LoanStatusChangedEvent mapToEvent(Loan loan) {
        return new LoanStatusChangedEvent(
                java.util.UUID.randomUUID(),
                loan.getLoanId().toString(),
                loan.getUserId().toString(),
                loan.getLoanStatus().name(),
                java.time.LocalDateTime.now()
        );
    }

    public void reviewLoan(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan with ID " + loanId + " not found."));

            //loanApproval ki responsibility loanApprovalService ki hai
        loanApprovalService.approveLoan(loan);
        loanEventProducer.publish(mapToEvent(loan));
        loanRepository.save(loan);
    }

    public LoanCreateRespDTO checkLoanStatus(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan with ID " + loanId + " not found."));
        return mapToDto(loan);
    }
}
