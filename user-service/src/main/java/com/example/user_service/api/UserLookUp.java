package com.example.user_service.api;

import com.example.user_service.entity.User;

import java.util.Optional;

public interface UserLookUp {

    public User getUserByEmail(String email);
}
