package com.example.LoanApplication.entity;


import com.example.LoanApplication.enums.Gender;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "users")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String email;//this email has to be unique for each user
    private int age;//this should have a check for age greater than 18
    private Gender gender;//this should have a check male or female or other
    private String phoneNumber;
    private Double loanAmount;//this should be non-negative
    private Double interestRate;//this should be non-negative
    private Double duration;//should be non-negative
    private LocalDateTime createdAt;//this should be set to current date and time automatically and not be provided by user

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
//what should the entity class look like then
//@valid annotation

