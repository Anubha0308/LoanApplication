package com.example.LoanApplication.loanService.controller;

import com.example.LoanApplication.loanService.dto.ApiResponse;
import com.example.LoanApplication.loanService.dto.LoanCreateReqDTO;
import com.example.LoanApplication.loanService.dto.LoanCreateRespDTO;
import com.example.LoanApplication.loanService.entity.Loan;
import com.example.LoanApplication.loanService.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping("/request-loan")
    public LoanCreateRespDTO availLoan(
            @Valid @RequestBody LoanCreateReqDTO loanCreateReqDTO) {

        LoanCreateRespDTO loanAvailed = loanService.requestLoan(loanCreateReqDTO);
        return ApiResponse.<LoanCreateRespDTO>builder()
                .success(true)
                .message("Loan request successful")
                .data(loanAvailed)
                .build();

    }
}
