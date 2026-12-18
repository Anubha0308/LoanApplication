package com.example.LoanApplication.userService.entity;


import com.example.LoanApplication.loanService.entity.Loan;
import com.example.LoanApplication.userService.enums.Gender;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "users")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String firstName;
    private String lastName;
    private String email;//this email has to be unique for each user
    private int age;//this should have a check for age greater than 18
    private Gender gender;//this should have a check male or female or other
    private String phoneNumber;
    private LocalDateTime createdAt;//this should be set to current date and time automatically and not be provided by user

    //this does not create a column
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Loan> loans = new ArrayList<>();
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
//what should the entity class look like then
//@valid annotation

