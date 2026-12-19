package com.example.LoanApplication.loanService.service;

import com.example.LoanApplication.loanService.dto.LoanCreateReqDTO;
import com.example.LoanApplication.loanService.dto.LoanCreateRespDTO;
import com.example.LoanApplication.loanService.entity.Loan;
import com.example.LoanApplication.loanService.enums.LoanStatus;
import com.example.LoanApplication.loanService.exception.UserNotFoundException;
import com.example.LoanApplication.loanService.repository.LoanRepository;
import com.example.LoanApplication.userService.api.UserLookUp;
import com.example.LoanApplication.userService.entity.User;
import org.springframework.stereotype.Service;

import java.util.Optional;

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
        Optional<User> user = userLookUp.getUserByEmail(
                loanCreateReqDTO.getUserEmail()
        );
        if(user.isEmpty()) {
            throw new UserNotFoundException("User with email " + loanCreateReqDTO.getUserEmail() + " not found.");
        }
        Loan loan = mapToEntity(loanCreateReqDTO, user.get());
        Loan loanResp = loanRepository.save(loan);
        return mapToDto(loanResp);
    }

    private Loan mapToEntity(LoanCreateReqDTO request, User user) {
        return Loan.builder()
                .user(user)
                .loanAmount(request.getLoanAmount())
                .interestRate(request.getInterestRate())
                .duration(request.getDuration())
                .build();
    }

    private LoanCreateRespDTO mapToDto(Loan loan) {
        return LoanCreateRespDTO.builder()
                .loanId(loan.getLoanId())
                .loanAmount(loan.getLoanAmount())
                .interestRate(loan.getInterestRate())
                .duration(loan.getDuration())
                .date(loan.getDate())
                .build();
    }

    public void reviewLoan(Long loanId) {
        Optional<Loan> loanOptional = loanRepository.findById(loanId);
        if (loanOptional.isPresent()) {
            Loan loan = loanOptional.get();
            //loanApproval ki responsibility loanApprovalService ki hai
            loanApprovalService.approveLoan(loan);

        } else {
            throw new RuntimeException("Loan with ID " + loanId + " not found.");
        }
    }

    public LoanCreateRespDTO checkLoanStatus(Long loanId) {
        Optional<Loan> loanOptional = loanRepository.findById(loanId);
        if (loanOptional.isPresent()) {
            Loan loan = loanOptional.get();
            return mapToDto(loan);

        } else {
            throw new RuntimeException("Loan with ID " + loanId + " not found.");
        }
    }
}
