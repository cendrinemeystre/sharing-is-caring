package com.example.domainservice;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import com.example.api.HelloWorldDto;
import com.example.api.HelloWorldService;
import com.example.infra.HelloWorldRepository;

@Transactional
public class HelloWorldServiceImpl implements HelloWorldService {
    private final HelloWorldRepository helloWorldRepository;
    private final ConverterHelloWorld converterHelloWorld;

    public HelloWorldServiceImpl(HelloWorldRepository helloWorldRepository, ConverterHelloWorld converterHelloWorld) {
        this.helloWorldRepository = helloWorldRepository;
        this.converterHelloWorld = converterHelloWorld;
    }

    @Override
    public List<HelloWorldDto> getHelloWorld() {
        return helloWorldRepository.findAll().stream().map(converterHelloWorld::convertToDto).toList();
    }

    @Override
    public void create(HelloWorldDto helloWorld) {
        helloWorldRepository.save(converterHelloWorld.convertToEntity(helloWorld));
    }
}
