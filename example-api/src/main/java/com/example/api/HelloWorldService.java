package com.example.api;

import java.util.List;

public interface HelloWorldService {
    List<HelloWorldDto> getHelloWorld();

    void create(HelloWorldDto helloWorld);
}
