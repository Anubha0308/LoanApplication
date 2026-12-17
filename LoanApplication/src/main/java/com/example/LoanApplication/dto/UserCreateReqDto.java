package com.example.LoanApplication.dto;

import com.example.LoanApplication.enums.Gender;
import jakarta.validation.constraints.*;
import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserCreateReqDto {

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Please enter a valid email")
    private String email;

    @Min(value = 19, message = "You must be above 18 years old")
    private int age;

    @NotNull(message = "Please select your gender")
    private Gender gender;

    @NotBlank(message = "Phone number is required")
    private String phoneNumber;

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
