package com.example.LoanApplication.service;

import com.example.LoanApplication.dto.UserCreateReqDto;
import com.example.LoanApplication.dto.UserCreateRespDto;
import com.example.LoanApplication.entity.User;
import com.example.LoanApplication.exception.DuplicateResourceException;
import com.example.LoanApplication.exception.UserNotFoundException;
import com.example.LoanApplication.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service

public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserCreateRespDto createUser(UserCreateReqDto userCreateReqDto) {
        User user = mapToEntity(userCreateReqDto);
        if(emailExists(user)) {
            throw new DuplicateResourceException(
                    "An account with this email already exists. Please use a different email.");
        }
        User userResp = userRepository.save(user);
        return mapToDto(userResp);

    }

    public UserCreateRespDto findUserByEmail(String email) {

        User user = userRepository.findAll()
                .stream()
                .filter(u -> u.getEmail().equals(email))
                .findFirst()
                .orElseThrow(() -> new UserNotFoundException(
                        "User with email " + email + " not found."));

        return mapToDto(user);
    }

    private User mapToEntity(UserCreateReqDto request) {

        return User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .age(request.getAge())
                .gender(request.getGender())
                .phoneNumber(request.getPhoneNumber())
                .loanAmount(request.getLoanAmount())
                .interestRate(request.getInterestRate())
                .duration(request.getDuration())
                .build();
    }
    private UserCreateRespDto mapToDto(User user) {

        return UserCreateRespDto.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .createdAt(user.getCreatedAt())
                .build();
    }

    private boolean emailExists(User user) {
        return userRepository.existsByEmail(user.getEmail());
    }
}
