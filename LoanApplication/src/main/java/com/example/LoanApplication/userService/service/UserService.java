package com.example.LoanApplication.userService.service;

import com.example.LoanApplication.common.exception.UserNotFoundException;
import com.example.LoanApplication.userService.api.UserLookUp;
import com.example.LoanApplication.userService.dto.UserCreateReqDto;
import com.example.LoanApplication.userService.dto.UserCreateRespDto;
import com.example.LoanApplication.userService.entity.User;
import com.example.LoanApplication.userService.enums.Gender;
import com.example.LoanApplication.userService.exception.DuplicateResourceException;
import com.example.LoanApplication.userService.repository.UserRepository;
import org.springframework.stereotype.Service;


@Service
public class UserService implements UserLookUp {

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

    @Override
    public User getUserByEmail(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(
                        "User with email " + email + " not found."));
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
                .gender(Gender.valueOf(request.getGender()))
                .phoneNumber(request.getPhoneNumber())
                .build();
    }
    private UserCreateRespDto mapToDto(User user) {

        return UserCreateRespDto.builder()
                .userId(user.getUserId())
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
