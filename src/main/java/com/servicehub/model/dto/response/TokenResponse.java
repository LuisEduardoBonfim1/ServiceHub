package com.servicehub.model.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Token de acesso JWT")
public record TokenResponse(@Schema(example = "Bearer") String tokenType, @Schema(description = "JWT assinado", example = "eyJhbGciOiJIUzI1NiJ9...") String accessToken, @Schema(example = "3600") long expiresIn) {}
