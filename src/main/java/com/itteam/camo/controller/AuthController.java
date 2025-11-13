package com.itteam.camo.controller;

import com.itteam.camo.dto.AuthRequest;
import com.itteam.camo.dto.AuthResponse;
import com.itteam.camo.security.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

  private final AuthService authService;

  public AuthController(AuthService authService) {
    this.authService = authService;
  }


  @PostMapping("/login")
  public AuthResponse login(@RequestBody AuthRequest request) {
    return authService.authenticate(request);
  }

  @PostMapping("/refresh")
  public AuthResponse refresh(@RequestHeader("Authorization") String refreshHeader) {
    String refreshToken = refreshHeader.replace("Bearer ", "");
    return authService.refreshToken(refreshToken);
  }
}
