package com.servicehub.model.dto.request;
import com.servicehub.model.entity.Role;
import jakarta.validation.constraints.*;
public record RegisterRequest(@NotBlank @Size(min=2,max=120) String fullName, @NotBlank @Email @Size(max=150) String email, @NotBlank @Size(min=8,max=72) String password, @NotNull Role role) {}
