package com.itteam.camo.config;

import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "jwt")
@Getter
@Setter
public class JwtConfigProperties {
    private String secret;
    private Integer expirationMs;
    private Integer refreshTokenMs;
    private Integer maxAttempt;
    private Long lockTime;
}
