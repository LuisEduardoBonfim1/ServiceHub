package com.servicehub.model.dto.request;
import io.swagger.v3.oas.annotations.media.Schema; import jakarta.validation.constraints.*;
@Schema(description="Campos opcionais para atualizar parcialmente um usuário")
public record UserPatchRequest(@Size(max=120) @Schema(example="Ana Souza Lima") String fullName, @Email @Size(max=150) @Schema(example="ana.lima@email.com") String email, @Size(min=6,max=255) @Schema(example="novaSenha123") String password, @Size(max=30) @Schema(example="(11) 98888-8888") String phone, @Schema(example="Eletricista residencial") String bio, @Size(max=500) String avatarUrl, Boolean active) {}
