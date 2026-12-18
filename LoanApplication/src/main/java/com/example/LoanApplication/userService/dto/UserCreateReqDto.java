package com.example.LoanApplication.userService.dto;

import com.example.LoanApplication.userService.enums.Gender;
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

}
