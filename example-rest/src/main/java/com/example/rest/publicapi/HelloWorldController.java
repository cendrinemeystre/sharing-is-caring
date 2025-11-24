package com.example.rest.publicapi;

import com.example.api.HelloWorldDto;
import com.example.api.HelloWorldService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@Tag(name = "helloWorld")
@RequestMapping(value = "/hello-world", produces = MediaType.APPLICATION_JSON_VALUE)
public class HelloWorldController {
    private final HelloWorldService helloWorldService;

    @Autowired
    public HelloWorldController(HelloWorldService helloWorldService) {
        this.helloWorldService = helloWorldService;
    }

    @Operation(summary = "Get all Hello World", description = "Get all Hello World")
    @ApiResponse(responseCode = "200", description = "successful operation")
    @GetMapping("/all")
    public List<HelloWorldDto> getHelloWorld() {
        return helloWorldService.getHelloWorld();
    }

    @Operation(summary = "Create Hello World", description = "Create Hello World")
    @ApiResponse(responseCode = "201", description = "successful operation")
    @PostMapping("/create")
    public void create(@NonNull @RequestBody HelloWorldDto helloWorldDto) {
        helloWorldDto.setId(UUID.randomUUID().toString());
        helloWorldService.create(helloWorldDto);
    }

}
