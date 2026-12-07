package com.servicehub.model.dto.response;
import java.time.LocalDateTime;
public record ReviewResponse(Long id, Long requestId, Integer rating, String comment, LocalDateTime createdAt) {}
