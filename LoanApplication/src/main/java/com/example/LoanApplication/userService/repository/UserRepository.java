package com.example.LoanApplication.userService.repository;

import com.example.LoanApplication.userService.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Boolean existsByEmail(String emailId);

    Optional<User> findByEmail(String email);
}
