package com.servicehub.service;

import com.servicehub.model.dto.request.LoginRequest;
import com.servicehub.model.dto.response.TokenResponse;
import com.servicehub.model.entity.UserEntity;
import com.servicehub.repository.UserRepository;
import com.servicehub.security.JwtProperties;
import com.servicehub.security.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {
    @Mock UserRepository users;
    @Mock PasswordEncoder encoder;
    @Mock JwtService jwt;
    private AuthService service;

    @BeforeEach void setUp() {
        JwtProperties properties = new JwtProperties();
        properties.setExpirationMinutes(60);
        service = new AuthService(users, encoder, jwt, properties);
    }

    @Test void returnsBearerTokenForValidActiveUser() {
        UserEntity user = user(true);
        when(users.findByEmail("ana@email.com")).thenReturn(Optional.of(user));
        when(encoder.matches("senha123", "bcrypt-hash")).thenReturn(true);
        when(jwt.generate(user)).thenReturn("token-assinado");

        TokenResponse token = service.login(new LoginRequest(" ANA@EMAIL.COM ", "senha123"));

        assertEquals("Bearer", token.tokenType());
        assertEquals("token-assinado", token.accessToken());
        assertEquals(3600, token.expiresIn());
    }

    @Test void rejectsWrongPasswordWithoutIssuingToken() {
        UserEntity user = user(true);
        when(users.findByEmail("ana@email.com")).thenReturn(Optional.of(user));
        when(encoder.matches("errada", "bcrypt-hash")).thenReturn(false);

        assertThrows(BadCredentialsException.class, () -> service.login(new LoginRequest("ana@email.com", "errada")));
        verifyNoInteractions(jwt);
    }

    @Test void rejectsInactiveUser() {
        when(users.findByEmail("ana@email.com")).thenReturn(Optional.of(user(false)));

        assertThrows(BadCredentialsException.class, () -> service.login(new LoginRequest("ana@email.com", "senha123")));
        verifyNoInteractions(jwt);
    }

    private UserEntity user(boolean active) {
        UserEntity user = new UserEntity();
        user.setId(1L); user.setEmail("ana@email.com"); user.setPasswordHash("bcrypt-hash"); user.setActive(active);
        return user;
    }
}
