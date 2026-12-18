package com.classbridge.userservice.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.core.io.Resource;

@ConfigurationProperties(prefix = "jwt")
public record JwtProperties(
        String issuer,
        long expiryMinutes,
        Resource privateKeyPath,
        Resource publicKeyPath
) {
}