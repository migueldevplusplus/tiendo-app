package com.miguelmora.tiendo_api.auth.dtos;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
   @NotBlank String username,
   @NotBlank String password
) {}
