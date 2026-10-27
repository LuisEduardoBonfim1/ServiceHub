package com.servicehub.model.dto.request;
import io.swagger.v3.oas.annotations.media.Schema; import jakarta.validation.constraints.*;
@Schema(description="Dados para criar ou substituir um usuário")
public record UserRequest(
 @NotBlank @Size(max=120) @Schema(description="Nome completo",example="Ana Souza") String fullName,
 @NotBlank @Email @Size(max=150) @Schema(description="E-mail único",example="ana.souza@email.com") String email,
 @NotBlank @Size(min=6,max=255) @Schema(description="Senha para demonstração acadêmica; não é retornada",example="senha123") String password,
 @Size(max=30) @Schema(description="Telefone",example="(11) 99999-9999") String phone,
 @Schema(description="Biografia",example="Eletricista com cinco anos de experiência") String bio,
 @Size(max=500) @Schema(description="URL do avatar",example="https://example.com/ana.jpg") String avatarUrl,
 @Schema(description="Indica se o usuário está ativo",example="true") Boolean active) {}
