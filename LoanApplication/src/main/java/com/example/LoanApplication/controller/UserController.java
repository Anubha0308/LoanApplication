package com.example.LoanApplication.controller;

import com.example.LoanApplication.dto.ApiResponse;
import com.example.LoanApplication.dto.UserCreateReqDto;
import com.example.LoanApplication.dto.UserCreateRespDto;
import com.example.LoanApplication.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/create-user")
    public ApiResponse<UserCreateRespDto> createUser(
            @Valid @RequestBody UserCreateReqDto userCreateReqDto) {

        UserCreateRespDto userCreated = userService.createUser(userCreateReqDto);
        return ApiResponse.<UserCreateRespDto>builder()
                .success(true)
                .message("User created successfully")
                .data(userCreated)
                .build();

    }

    @GetMapping("/find-by-email/{email}")
    public ApiResponse<UserCreateRespDto> findUserByEmail(@PathVariable String email) {

        UserCreateRespDto user = userService.findUserByEmail(email);
        return ApiResponse.<UserCreateRespDto>builder()
                .success(true)
                .message("User found successfully")
                .data(user)
                .build();
    }

}
