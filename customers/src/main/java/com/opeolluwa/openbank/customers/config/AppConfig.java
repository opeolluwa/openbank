package com.opeolluwa.openbank.customers.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app")
public record AppConfig(AppEnvironment environment) {
}
