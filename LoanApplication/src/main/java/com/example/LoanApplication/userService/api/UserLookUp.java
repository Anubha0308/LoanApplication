package com.example.LoanApplication.userService.api;

import com.example.LoanApplication.userService.entity.User;

import java.util.Optional;

public interface UserLookUp {

    public User getUserByEmail(String email);
}
