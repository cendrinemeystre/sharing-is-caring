package com.example.server.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "example")
public class ConfigProperties {
//    @NotBlank
//    private String contextPath;
//
//    public String getContextPath() {
//        return contextPath;
//    }
//
//    public void setContextPath(String contextPath) {
//        this.contextPath = contextPath;
//    }
}
