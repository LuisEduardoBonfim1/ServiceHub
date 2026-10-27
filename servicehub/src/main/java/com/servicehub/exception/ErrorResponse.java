package com.servicehub.exception; import io.swagger.v3.oas.annotations.media.Schema; import java.time.LocalDateTime; import java.util.Map;
@Schema(description="Resposta padronizada de erro") public record ErrorResponse(LocalDateTime timestamp, Integer status, String error, String message, String path, Map<String,String> fields) {}
