package com.example.LoanApplication.loanService.service;

import com.example.LoanApplication.loanService.dto.LoanCreateReqDTO;
import com.example.LoanApplication.loanService.dto.LoanCreateRespDTO;
import com.example.LoanApplication.loanService.entity.Loan;
import com.example.LoanApplication.loanService.repository.LoanRepository;
import org.springframework.stereotype.Service;

@Service
public class LoanService {

    private final LoanRepository loanRepository;

    public LoanService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    public LoanCreateRespDTO requestLoan(LoanCreateReqDTO loanCreateReqDTO) {

        Loan loan = mapToEntity(loanCreateReqDTO);
        Loan loanResp = loanRepository.save(loan);
        //return mapToDto(loanResp);
    }

    private Loan mapToEntity(LoanCreateReqDTO request) {
//        return Loan.builder()
//                .userId(request.getUserId())
//                .loanAmount(request.getLoanAmount())
//                .interestRate(request.getInterestRate())
//                .duration(request.getDuration())

    }

}
