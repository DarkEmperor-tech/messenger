package com.example.messenger.service.impl;

import com.example.messenger.model.User;
import com.example.messenger.model.dto.UserRegistrationDto;
import com.example.messenger.repository.UserRepository;
import com.example.messenger.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public User register(UserRegistrationDto dto) {
        User user = User.builder()
                .username(dto.getUsername())
                .displayName(dto.getDisplayName())
                .passwordHash(passwordEncoder.encode(dto.getPassword()))
                .role("USER")
                .build();
        return userRepository.save(user);
    }

    @Override
    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalStateException("User not found"));
    }
}
