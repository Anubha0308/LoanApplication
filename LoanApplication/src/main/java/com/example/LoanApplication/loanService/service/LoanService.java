package com.example.LoanApplication.loanService.service;

import com.example.LoanApplication.loanService.dto.LoanCreateReqDTO;
import com.example.LoanApplication.loanService.dto.LoanCreateRespDTO;
import com.example.LoanApplication.loanService.entity.Loan;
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

    public LoanService(UserLookUp userLookUp, LoanRepository loanRepository) {
        this.userLookUp = userLookUp;
        this.loanRepository = loanRepository;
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

}
