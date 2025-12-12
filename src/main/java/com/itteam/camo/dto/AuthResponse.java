package com.itteam.camo.dto;

import lombok.Data;

import java.util.List;

public record AuthResponse(
    String authenticationToken,
    String refreshToken,
    Data expiresAt,
    String username,
    List<String> roles) { }
