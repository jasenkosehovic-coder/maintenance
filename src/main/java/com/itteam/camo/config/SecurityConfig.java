package com.itteam.camo.config;

import com.itteam.camo.security.JwtAuthFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

  private final JwtAuthFilter jwtAuthFilter;
  private final CorsConfigProperties corsConfigProperties;

  public SecurityConfig(JwtAuthFilter jwtAuthFilter, CorsConfigProperties corsConfigProperties) {
    this.jwtAuthFilter = jwtAuthFilter;
    this.corsConfigProperties = corsConfigProperties;
  }

  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
        .csrf(csrf -> csrf.disable())
        .cors(Customizer.withDefaults())
        .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/api/v1/auth/**").permitAll()
            .requestMatchers("/api/v1/appinfo").permitAll()
            .requestMatchers(
                "/swagger-ui/**",
                "/v3/api-docs/**",
                "/v3/api-docs.yaml",
                "/swagger-resources/**",
                "/webjars/**"
            ).permitAll()
            .requestMatchers("/api/v1/admin/**").hasRole("admin")
            .requestMatchers("/api/v1/**").hasRole("user")
            //.requestMatchers("/api/**").permitAll()//TODO this is just for developing
            .anyRequest().authenticated()
        )
        .addFilterBefore(jwtAuthFilter,
            org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class);

    return http.build();
  }

  @Bean
  public CorsConfigurationSource corsConfigurationSource() {
    CorsConfiguration config = new CorsConfiguration();
    config.setAllowedOriginPatterns(split(corsConfigProperties.getAllowedOrigins()));
    config.setAllowedMethods(split(corsConfigProperties.getAllowedMethods()));
    config.setAllowedHeaders(split(corsConfigProperties.getAllowedHeaders()));
    config.setExposedHeaders(split(corsConfigProperties.getExposedHeaders()));
    config.setAllowCredentials(corsConfigProperties.getAllowCredentials());
    config.setMaxAge(3600L);

    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/**", config);
    return source;
  }

  @Bean
  public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
    return config.getAuthenticationManager();
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    //return new BCryptPasswordEncoder(); //TODO samo za testiranja, u produkciji se mora koristiti BCryptPasswordEncoder
    return NoOpPasswordEncoder.getInstance();
  }

  private static List<String> split(String value) {
    if (value == null || value.isBlank()) {
      return List.of();
    }

    if ("*".equals(value.trim())) {
      return List.of("*");
    }

    return List.of(value.split("\\s*,\\s*"));
  }
}
