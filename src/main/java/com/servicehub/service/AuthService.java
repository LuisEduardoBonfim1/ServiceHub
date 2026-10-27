package com.servicehub.service;

import com.servicehub.model.dto.request.LoginRequest;
import com.servicehub.model.dto.response.TokenResponse;
import com.servicehub.model.entity.UserEntity;
import com.servicehub.repository.UserRepository;
import com.servicehub.security.JwtProperties;
import com.servicehub.security.JwtService;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service public class AuthService {
    private final UserRepository users; private final PasswordEncoder encoder; private final JwtService jwt; private final JwtProperties properties;
    public AuthService(UserRepository users, PasswordEncoder encoder, JwtService jwt, JwtProperties properties) { this.users=users; this.encoder=encoder; this.jwt=jwt; this.properties=properties; }
    public TokenResponse login(LoginRequest request) {
        UserEntity user = users.findByEmail(request.email().trim().toLowerCase()).orElseThrow(() -> new BadCredentialsException("Credenciais inválidas"));
        if (!user.isActive() || !encoder.matches(request.password(), user.getPasswordHash())) throw new BadCredentialsException("Credenciais inválidas");
        return new TokenResponse("Bearer", jwt.generate(user), properties.getExpirationMinutes() * 60);
    }
}
