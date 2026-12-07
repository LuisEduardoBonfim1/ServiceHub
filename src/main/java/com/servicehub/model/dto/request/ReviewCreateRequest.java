package com.servicehub.model.dto.request;
import jakarta.validation.constraints.*;
public record ReviewCreateRequest(@NotNull @Min(1) @Max(5) Integer rating, @Size(max=1000) String comment) {}
