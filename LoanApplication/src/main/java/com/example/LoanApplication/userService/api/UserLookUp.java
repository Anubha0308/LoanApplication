package com.example.LoanApplication.userService.api;

import com.example.LoanApplication.userService.entity.User;

import java.util.Optional;

public interface UserLookUp {

    public Optional<User> getUserByEmail(String email);
}
