package com.servicehub.model.dto.request;
import io.swagger.v3.oas.annotations.media.Schema; import jakarta.validation.constraints.*; import java.math.BigDecimal;
@Schema(description="Campos opcionais para atualizar parcialmente um serviço")
public record ServicePatchRequest(@Size(max=150) @Schema(example="Instalação de ventilador") String title, String description, @DecimalMin(value="0.0") @Schema(example="200.00") BigDecimal price, @Size(max=80) String category, Long providerId, Boolean active) {}
