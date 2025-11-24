package com.example.domainservice;


import com.example.domain.HelloWorld;
import com.example.api.HelloWorldDto;
import jakarta.persistence.Converter;
import org.modelmapper.ModelMapper;

@Converter
public class ConverterHelloWorld {
    private final ModelMapper modelMapper;

    public ConverterHelloWorld(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public HelloWorld convertToEntity(HelloWorldDto dto) {
        return modelMapper.map(dto, HelloWorld.class);
    }

    public HelloWorldDto convertToDto(HelloWorld helloWorld) {
        return modelMapper.map(helloWorld, HelloWorldDto.class);
    }
}
