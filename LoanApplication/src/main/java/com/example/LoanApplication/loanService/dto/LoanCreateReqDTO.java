package com.example.LoanApplication.loanService.dto;


import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LoanCreateReqDTO {

    @NotBlank(message = "User ID is required")
    private Long userId;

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