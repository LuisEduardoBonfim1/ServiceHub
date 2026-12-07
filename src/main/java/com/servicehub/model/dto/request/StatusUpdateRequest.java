package com.servicehub.model.dto.request;
import com.servicehub.model.entity.RequestStatus;
import jakarta.validation.constraints.NotNull;
public record StatusUpdateRequest(@NotNull RequestStatus status) {}
