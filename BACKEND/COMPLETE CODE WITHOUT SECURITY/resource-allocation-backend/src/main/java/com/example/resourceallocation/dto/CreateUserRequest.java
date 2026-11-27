package com.example.resourceallocation.dto;
import com.example.resourceallocation.model.Role;
import jakarta.validation.constraints.*;
public record CreateUserRequest(@NotBlank String name,@Email @NotBlank String email, Role role) {}
