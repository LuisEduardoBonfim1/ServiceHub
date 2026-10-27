package com.servicehub.security;

import com.servicehub.model.entity.UserEntity;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.Date;

@Service
public class JwtService {
    private final SecretKey key;
    private final JwtProperties properties;

    public JwtService(SecretKey key, JwtProperties properties) { this.key = key; this.properties = properties; }

    public String generate(UserEntity user) {
        Instant now = Instant.now();
        return Jwts.builder().subject(user.getEmail()).claim("uid", user.getId())
                .issuedAt(Date.from(now)).expiration(Date.from(now.plusSeconds(properties.getExpirationMinutes() * 60)))
                .signWith(key).compact();
    }

    public UserPrincipal parse(String token) {
        Claims claims = Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
        Object id = claims.get("uid");
        if (!(id instanceof Number number) || claims.getSubject() == null) throw new IllegalArgumentException("Token inválido");
        return new UserPrincipal(number.longValue(), claims.getSubject());
    }

    static SecretKey keyFromBase64(String secret) { return Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret)); }
}
