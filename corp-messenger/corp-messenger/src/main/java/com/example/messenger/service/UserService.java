package com.example.messenger.service;

import com.example.messenger.model.User;
import com.example.messenger.model.dto.UserRegistrationDto;

public interface UserService {

    User register(UserRegistrationDto dto);

    User getCurrentUser();
}
