package com.example.server;

import org.slf4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.example")
public class ServerApplication {
    private static final Logger LOGGER = org.slf4j.LoggerFactory.getLogger(ServerApplication.class);
    public static final String SPRING_SECURITY_OAUTH_2_RESOURCESERVER_JWT_ISSUER_URI_KEY = "spring.security.oauth2.resourceserver.jwt.issuer-uri";

    public static void main(String[] args) {
        LOGGER.info("Starting exampleServerApplication...");
        SpringApplication.run(ServerApplication.class, args);
    }

}
