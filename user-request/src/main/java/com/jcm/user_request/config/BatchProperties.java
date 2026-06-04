package com.jcm.user_request.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "batch")
public record BatchProperties( 
    Integer chunkSize,
    Integer pageSize) {}
