package com.example.domainservice.config;

import com.example.api.HelloWorldService;
import com.example.domainservice.ConverterHelloWorld;
import com.example.domainservice.HelloWorldServiceImpl;
import com.example.infra.HelloWorldRepository;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

@Configuration
public class DomainServiceConfig {
    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

    @Bean
    public ConverterHelloWorld converterHelloWorld() {
        return new ConverterHelloWorld(modelMapper());
    }

    @Bean
    @Lazy
    HelloWorldService helloWorldService(HelloWorldRepository helloWorldRepository) {
        return new HelloWorldServiceImpl(helloWorldRepository, new ConverterHelloWorld(modelMapper()));
    }
}
