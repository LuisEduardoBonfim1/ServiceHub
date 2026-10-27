package com.servicehub.security;

import com.servicehub.model.entity.UserEntity;
import io.jsonwebtoken.ExpiredJwtException;
import org.junit.jupiter.api.Test;

import javax.crypto.SecretKey;

import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {
    private static final String SECRET = "MDEyMzQ1Njc4OWFiY2RlZjAxMjM0NTY3ODlhYmNkZWY=";

    @Test void generatesAndParsesToken() {
        JwtProperties properties = new JwtProperties();
        properties.setExpirationMinutes(60);
        SecretKey key = JwtService.keyFromBase64(SECRET);
        JwtService service = new JwtService(key, properties);
        UserEntity user = new UserEntity(); user.setId(7L); user.setEmail("ana@email.com");

        UserPrincipal principal = service.parse(service.generate(user));

        assertEquals(7L, principal.id());
        assertEquals("ana@email.com", principal.email());
    }

    @Test void rejectsExpiredToken() {
        JwtProperties properties = new JwtProperties();
        properties.setExpirationMinutes(-1);
        JwtService service = new JwtService(JwtService.keyFromBase64(SECRET), properties);
        UserEntity user = new UserEntity(); user.setId(7L); user.setEmail("ana@email.com");

        assertThrows(ExpiredJwtException.class, () -> service.parse(service.generate(user)));
    }
}
