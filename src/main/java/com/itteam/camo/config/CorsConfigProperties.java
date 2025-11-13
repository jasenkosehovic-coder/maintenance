package com.itteam.camo.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "cors-configuration")
@Getter
@Setter
public class CorsConfigProperties {
    private String allowedOrigins;
    private String allowedHeaders;
    private String allowedMethods;
    private String exposedHeaders;
    private Boolean allowCredentials;
}
