package com.example.messenger;

import com.example.messenger.model.User;
import com.example.messenger.model.dto.UserRegistrationDto;
import com.example.messenger.repository.UserRepository;
import com.example.messenger.service.impl.UserServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class UserServiceImplTest {

    @Test
    void registerShouldEncodePassword() {
        UserRepository repo = mock(UserRepository.class);
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        UserServiceImpl service = new UserServiceImpl(repo, encoder);

        when(repo.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        UserRegistrationDto dto = new UserRegistrationDto();
        dto.setUsername("test");
        dto.setDisplayName("Test User");
        dto.setPassword("pass");

        User user = service.register(dto);
        assertNotNull(user.getPasswordHash());
    }
}
