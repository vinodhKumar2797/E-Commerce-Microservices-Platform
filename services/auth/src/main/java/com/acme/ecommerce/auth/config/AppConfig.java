package com.acme.ecommerce.auth.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import jakarta.annotation.PostConstruct;

// Singleton through Spring's default singleton scope
@Configuration
public class AppConfig {

    @Value("${security.jwt.secret:dev-secret-change}")
    private String jwtSecret;

    @Value("${security.jwt.accessTtlSeconds:900}")
    private long accessTtlSeconds;

    @Value("${security.jwt.refreshTtlSeconds:1209600}")
    private long refreshTtlSeconds;

    @PostConstruct
    public void init() {
        TokenProvider.INSTANCE.initialize(jwtSecret, accessTtlSeconds, refreshTtlSeconds);
    }
}


