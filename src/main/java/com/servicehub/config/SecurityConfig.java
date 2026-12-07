package com.servicehub.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.ProblemDetail;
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
import org.springframework.http.HttpStatus;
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
                .requestMatchers("/api/v1/auth/**", "/api/v1/info", "/actuator/health", "/actuator/info", "/docs/**", "/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**", "/graphiql/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/v1/services/**").permitAll()
                .requestMatchers("/actuator/**").hasRole("ADMIN").anyRequest().authenticated())
            .cors(c->c.configurationSource(request->{var x=new org.springframework.web.cors.CorsConfiguration();x.setAllowedOrigins(java.util.Arrays.asList(System.getenv().getOrDefault("CORS_ALLOWED_ORIGINS","http://localhost:5173").split(",")));x.setAllowedMethods(java.util.List.of("GET","POST","PUT","PATCH","DELETE","OPTIONS"));x.setAllowedHeaders(java.util.List.of("Authorization","Content-Type","X-Request-Id"));return x;}))
            .exceptionHandling(e -> e.authenticationEntryPoint((request, response, exception) -> writeError(response, mapper, 401, "Unauthorized", "Autenticação necessária", request.getRequestURI()))
                .accessDeniedHandler((request, response, exception) -> writeError(response, mapper, 403, "Forbidden", "Acesso negado", request.getRequestURI())))
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
    private void writeError(HttpServletResponse response, ObjectMapper mapper, int status, String error, String message, String path) throws java.io.IOException {
        response.setStatus(status); response.setContentType("application/problem+json");
        ProblemDetail p=ProblemDetail.forStatusAndDetail(HttpStatus.valueOf(status),message);p.setType(java.net.URI.create("urn:servicehub:problem:"+(status==401?"unauthorized":"forbidden")));p.setInstance(java.net.URI.create(path));mapper.writeValue(response.getOutputStream(), p);
    }
}
