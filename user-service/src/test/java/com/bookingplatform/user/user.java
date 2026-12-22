package com.bookingplatform.user;

// src/test/java/com/bookingplatform/user/user/UserServiceTest.java

import com.bookingplatform.user.common.EmailAlreadyExistsException;
import com.bookingplatform.user.role.RoleRepository;
import com.bookingplatform.user.user.UserRepository;
import com.bookingplatform.user.user.UserService;
import com.bookingplatform.user.user.dto.RegisterRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    UserRepository users;
    @Mock RoleRepository roles;
    @Mock PasswordEncoder encoder;
    @InjectMocks
    UserService service;

    @Test
    void registerFailsWhenEmailExists() {
        when(users.existsByEmailIgnoreCase("a@b.com")).thenReturn(true);

        assertThrows(EmailAlreadyExistsException.class,
                () -> service.register(new RegisterRequest("A", "a@b.com", "password123", null)));

        verify(users, never()).saveAndFlush(any());
    }
}