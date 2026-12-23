package com.example.user_service.service;

import com.example.user_service.exception.UserNotFoundException;
import com.example.user_service.dto.UserCreateReqDto;
import com.example.user_service.dto.UserCreateRespDto;
import com.example.user_service.entity.User;
import com.example.user_service.enums.Gender;
import com.example.user_service.exception.DuplicateResourceException;
import com.example.user_service.repository.UserRepository;
import org.springframework.stereotype.Service;


@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserCreateRespDto createUser(UserCreateReqDto userCreateReqDto) {
        User user = mapToEntity(userCreateReqDto);
        if(emailExists(user.getEmail())) {
            throw new DuplicateResourceException(
                    "An account with this email already exists. Please use a different email.");
        }
        User userResp = userRepository.save(user);
        return mapToDto(userResp);

    }

    public UserCreateRespDto findUserByEmail(String email) {

        User user = userRepository.findByEmail(email)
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
                .phoneNumber(user.getPhoneNumber())
                .createdAt(user.getCreatedAt())
                .build();
    }

    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }
}
