package com.servicehub.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.servicehub.exception.ErrorResponse;
import com.servicehub.security.JwtAuthenticationFilter;
import com.servicehub.security.JwtProperties;
import com.servicehub.security.JwtService;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import javax.crypto.SecretKey;
import java.time.LocalDateTime;

@Configuration @EnableWebSecurity @EnableMethodSecurity @EnableConfigurationProperties(JwtProperties.class)
public class SecurityConfig {
    @Bean PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }
    @Bean SecretKey jwtSecretKey(JwtProperties properties) {
        try {
            byte[] secret = Decoders.BASE64.decode(properties.getSecret());
            if (secret.length < 32) throw new IllegalStateException("JWT_SECRET deve ter ao menos 32 bytes em Base64");
            return Keys.hmacShaKeyFor(secret);
        } catch (IllegalArgumentException e) { throw new IllegalStateException("JWT_SECRET precisa ser uma chave Base64 válida", e); }
    }
    @Bean SecurityFilterChain filterChain(HttpSecurity http, JwtAuthenticationFilter jwtFilter, ObjectMapper mapper) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable).sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/v1/auth/**", "/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**", "/graphiql/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/v1/users").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/v1/services/**").permitAll()
                .anyRequest().authenticated())
            .exceptionHandling(e -> e.authenticationEntryPoint((request, response, exception) -> writeError(response, mapper, 401, "Unauthorized", "Autenticação necessária", request.getRequestURI()))
                .accessDeniedHandler((request, response, exception) -> writeError(response, mapper, 403, "Forbidden", "Acesso negado", request.getRequestURI())))
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
    private void writeError(HttpServletResponse response, ObjectMapper mapper, int status, String error, String message, String path) throws java.io.IOException {
        response.setStatus(status); response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        mapper.writeValue(response.getOutputStream(), new ErrorResponse(LocalDateTime.now(), status, error, message, path, null));
    }
}
