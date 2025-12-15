package com.itteam.camo.security;

import com.itteam.camo.entites.Users;
import com.itteam.camo.repositories.RevokedTokensRepository;
import com.itteam.camo.repositories.UsersRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.stream.Collectors;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

  private final JwtService jwtService;
  private final UsersRepository usersRepository;
  private final RevokedTokensRepository revokedTokensRepository;

  public JwtAuthFilter(JwtService jwtService,
      UsersRepository usersRepository,
      RevokedTokensRepository revokedTokensRepository) {
    this.jwtService = jwtService;
    this.usersRepository = usersRepository;
    this.revokedTokensRepository = revokedTokensRepository;
  }

  @SuppressWarnings("null")
  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
      throws ServletException, IOException {

    String path = request.getRequestURI();
    // Skip auth endpoints to avoid touching tokens during login/refresh/logout
    if (path.contains("/api/v1/auth/")) {
      chain.doFilter(request, response);
      return;
    }

    final String authHeader = request.getHeader("Authorization");
    final String jwt;
    final String username;

    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
      chain.doFilter(request, response);
      return;
    }

    jwt = authHeader.substring(7);
    username = jwtService.extractUsername(jwt);
    if (revokedTokensRepository.existsByToken(jwt)) {
      chain.doFilter(request, response);
      return;
    }

    if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

      if (jwtService.isTokenNotExpired(jwt)) {

        Users user = usersRepository.findByUserName(username)
            .orElse(null);

        if (user != null) {
          var authorities = user.getUserRoleses().stream()
              .map(ur -> new SimpleGrantedAuthority("ROLE_" + ur.getRoles().getRoleCode()))
              .collect(Collectors.toList());

          UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(username, null,
              authorities);

          authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
          SecurityContextHolder.getContext().setAuthentication(authToken);
        }
      }
    }
    chain.doFilter(request, response);
  }
}