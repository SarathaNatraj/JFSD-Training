package com.example.resourceallocation.dto;
import jakarta.validation.constraints.NotNull;
public record AllocationCreateRequest(@NotNull Long userId,@NotNull Long resourceId) {}
