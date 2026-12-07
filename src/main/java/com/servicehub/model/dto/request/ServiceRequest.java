package com.servicehub.model.dto.request;
import io.swagger.v3.oas.annotations.media.Schema; import jakarta.validation.constraints.*; import java.math.BigDecimal;
@Schema(description="Dados para criar ou substituir um serviço")
public record ServiceRequest(@NotBlank @Size(max=150) @Schema(example="Instalação de ventilador de teto") String title, @Size(max=4000) @Schema(example="Instalação segura com materiais inclusos") String description, @NotNull @DecimalMin(value="0.01") @Schema(example="180.00") BigDecimal price, @NotBlank @Size(max=80) @Schema(example="ELETRICA") String category, @Schema(description="Ignorado; o prestador vem do token") Long providerId, @Schema(example="true") Boolean active) {}
