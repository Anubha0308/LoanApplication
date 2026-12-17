package com.example.LoanApplication.controller;

import com.example.LoanApplication.dto.ApiResponse;
import com.example.LoanApplication.dto.UserCreateReqDto;
import com.example.LoanApplication.dto.UserCreateRespDto;
import com.example.LoanApplication.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

}
