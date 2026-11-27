package com.example.resourceallocation.dto;
import jakarta.validation.constraints.NotBlank;
public record CreateResourceRequest(@NotBlank String name,String description) {}
