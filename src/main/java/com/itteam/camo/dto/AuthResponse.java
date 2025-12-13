package com.itteam.camo.dto;

import java.util.List;
import java.util.Date;

public record AuthResponse(
    String authenticationToken,
    String refreshToken,
    Date expiresAt,
    String username,
    List<String> roles) { }
