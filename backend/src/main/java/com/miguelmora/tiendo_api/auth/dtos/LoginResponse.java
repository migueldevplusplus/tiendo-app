package com.miguelmora.tiendo_api.auth.dtos;

public record LoginResponse(
        String accessToken,
        String username,
        String role
) {}
