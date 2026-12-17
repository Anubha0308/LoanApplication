package com.example.LoanApplication.repository;

import com.example.LoanApplication.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    Boolean existsByEmail(String emailId);
}
