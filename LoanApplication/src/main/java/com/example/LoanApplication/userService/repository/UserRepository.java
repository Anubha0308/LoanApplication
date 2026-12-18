package com.example.LoanApplication.userService.repository;

import com.example.LoanApplication.userService.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    Boolean existsByEmail(String emailId);
}
