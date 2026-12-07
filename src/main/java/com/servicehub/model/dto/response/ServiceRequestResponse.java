package com.servicehub.model.dto.response;
import com.servicehub.model.entity.RequestStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;
public record ServiceRequestResponse(Long id, Long serviceId, Long clientId, Long providerId, RequestStatus status, BigDecimal totalPrice, LocalDateTime scheduledAt, String notes, LocalDateTime createdAt, LocalDateTime updatedAt) {}
