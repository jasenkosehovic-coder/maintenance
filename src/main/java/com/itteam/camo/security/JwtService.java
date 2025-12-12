package com.itteam.camo.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import com.itteam.camo.config.JwtConfigProperties;
import com.itteam.camo.entites.Users;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import javax.crypto.SecretKey;

@Service
@AllArgsConstructor
public class JwtService {

  private final JwtConfigProperties jwtConfigProperties;

  private Key getSignKey() {
    byte[] keyBytes = Decoders.BASE64.decode(
        java.util.Base64.getEncoder().encodeToString(jwtConfigProperties.getSecret().getBytes())
    );
    return Keys.hmacShaKeyFor(keyBytes);
  }

  public String generateAccessToken(String username, List<String> roles) {
    return Jwts.builder()
        .subject(username)
        .claim("roles", roles)
        .issuedAt(new Date())
        .expiration(new Date(System.currentTimeMillis() + jwtConfigProperties.getExpirationMs()))
        .signWith(getSignKey())
        .compact();
  }

  public String generateRefreshToken(String username) {
    return Jwts.builder()
        .subject(username)
        .issuedAt(new Date())
        .expiration(new Date(System.currentTimeMillis() + jwtConfigProperties.getRefreshTokenMs()))
        .signWith(getSignKey())
        .compact();
  }

  public String extractUsername(String token) {
    return extractClaim(token, Claims::getSubject);
  }

  public Date extractExpiration(String token) {
    return extractClaim(token, Claims::getExpiration);
  }

  public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
    return claimsResolver.apply(extractAllClaims(token));
  }

  private Claims extractAllClaims(String token) {
    return Jwts.parser()
        .verifyWith((SecretKey) getSignKey())
        .build()
        .parseSignedClaims(token)
        .getPayload();
  }

  public boolean isTokenNotExpired(String token) {
    return extractExpiration(token).after(new Date());
  }

  public boolean isRefreshTokenValid(String token, Users user) {
    return token.equals(user.getRefreshToken()) && isTokenNotExpired(token);
  }
}