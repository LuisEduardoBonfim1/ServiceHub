package com.servicehub.model.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Credenciais de acesso")
public record LoginRequest(@NotBlank @Email @Schema(example = "ana.souza@email.com") String email,
                           @NotBlank @Size(min = 6, max = 255) @Schema(example = "senha123") String password) {}
