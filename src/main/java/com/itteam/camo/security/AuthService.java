package com.itteam.camo.security;

import com.itteam.camo.dto.AuthRequest;
import com.itteam.camo.dto.AuthResponse;
import com.itteam.camo.exception.AuthenticationFailedException;
import com.itteam.camo.repositories.UsersRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthService {

  private final UsersRepository userRepository;
  private final JwtService jwtService;
  private final AuthenticationManager authenticationManager;

  public AuthService(UsersRepository userRepository, JwtService jwtService,
      AuthenticationManager authenticationManager) {
    this.userRepository = userRepository;
    this.jwtService = jwtService;
    this.authenticationManager = authenticationManager;
  }

  public AuthResponse authenticate(AuthRequest request) {
    authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(request.username(), request.password()));

    var user = userRepository.findByUserAndPass(request.username(), request.password()).orElseThrow(() -> new AuthenticationFailedException("BadCredentials for: " + request.username()));

    var accessToken = jwtService.generateAccessToken(
        org.springframework.security.core.userdetails.User.withUsername(user.getUserName())
            .password(user.getUserPassword())
            .roles(String.valueOf(user.getUserRoleses()))
            .build());

    var refreshToken = jwtService.generateRefreshToken(
        org.springframework.security.core.userdetails.User.withUsername(user.getUserName())
            .password(user.getUserPassword())
            .roles(String.valueOf(user.getUserRoleses()))
            .build());

    user.setRefreshToken(refreshToken);
    user.setLastLogin(LocalDateTime.now());
    userRepository.save(user);

    return new AuthResponse(accessToken, refreshToken);
  }

  public AuthResponse refreshToken(String refreshToken) {
    var username = jwtService.extractUsername(refreshToken);
    var user = userRepository.findByUserName(username).orElseThrow(() -> new AuthenticationFailedException("User not found: " + username));

    if (!refreshToken.equals(user.getRefreshToken()) ||
        !jwtService.isTokenValid(refreshToken,
            org.springframework.security.core.userdetails.User
                .withUsername(username)
                .password(user.getUserPassword())
                .roles(String.valueOf(user.getUserRoleses())).build())) {
      throw new BadCredentialsException("Invalid refresh token");
    }

    var newAccess = jwtService.generateAccessToken(
        org.springframework.security.core.userdetails.User
            .withUsername(username)
            .password(user.getUserPassword())
            .roles(String.valueOf(user.getUserRoleses()))
            .build());

    var newRefresh = jwtService.generateRefreshToken(
        org.springframework.security.core.userdetails.User
            .withUsername(username)
            .password(user.getUserPassword())
            .roles(String.valueOf(user.getUserRoleses()))
            .build());

    user.setRefreshToken(newRefresh);
    userRepository.save(user);

    return new AuthResponse(newAccess, newRefresh);
  }
}
