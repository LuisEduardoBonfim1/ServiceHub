package com.servicehub.model.dto.response;
import io.swagger.v3.oas.annotations.media.Schema; import java.math.BigDecimal; import java.time.LocalDateTime;
@Schema(description="Dados de um serviço anunciado")
public record ServiceResponse(@Schema(example="1") Long id, @Schema(example="Instalação de ventilador de teto") String title, String description, @Schema(example="180.00") BigDecimal price, @Schema(example="Elétrica") String category, @Schema(example="1") Long providerId, Boolean active, LocalDateTime createdAt) {}
