package com.itteam.camo.controller;

import com.itteam.camo.security.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminController {

  private final AuthService authService;

  public AdminController(AuthService authService) {
    this.authService = authService;
  }

  @PostMapping("/revoke")
  @PreAuthorize("hasRole('admin')")
  public ResponseEntity<String> revokeToken(@RequestBody String accessToken) {
    authService.revokeAccessToken(accessToken);
    return ResponseEntity.ok("Token revoked successfully");
  }
}