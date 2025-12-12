package com.itteam.camo.controller;

import com.itteam.camo.dto.AuthRequest;
import com.itteam.camo.dto.AuthResponse;
import com.itteam.camo.dto.LoginData;
import com.itteam.camo.security.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

  private final AuthService authService;

  public AuthController(AuthService authService) {
    this.authService = authService;
  }

  @PostMapping("/login")
  public ResponseEntity<LoginData> login(@RequestBody AuthRequest request,
      HttpServletRequest httpRequest) {
    return ResponseEntity.ok(authService.authenticate(request, httpRequest));
  }

  @PostMapping("/refresh")
  public ResponseEntity<AuthResponse> refresh(@RequestHeader("Authorization") String refreshHeader) {
    String refreshToken = refreshHeader.replace("Bearer ", "");
    return ResponseEntity.ok(authService.refreshToken(refreshToken));
  }
  @PostMapping("/logout")
  public ResponseEntity<String> logout(@RequestHeader("Username") String username) {
    String un = SecurityContextHolder.getContext().getAuthentication().getName();
    authService.logout(un);
    return ResponseEntity.ok("Logged out successfully");
  }

}
