package com.servicehub.model.dto.request;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
public record ServiceRequestCreate(@NotNull @Positive Long serviceId, @Future LocalDateTime scheduledAt, @Size(max=1000) String notes) {}
