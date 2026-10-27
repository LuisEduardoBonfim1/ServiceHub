package com.servicehub.model.dto.response;
import io.swagger.v3.oas.annotations.media.Schema; import java.time.LocalDateTime;
@Schema(description="Dados públicos de um usuário")
public record UserResponse(@Schema(example="1") Long id, @Schema(example="Ana Souza") String fullName, @Schema(example="ana.souza@email.com") String email, String phone, String bio, String avatarUrl, Boolean active, LocalDateTime createdAt, LocalDateTime updatedAt) {}
