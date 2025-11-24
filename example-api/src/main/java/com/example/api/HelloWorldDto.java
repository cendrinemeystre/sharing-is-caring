package com.example.api;

import java.io.Serializable;

public class HelloWorldDto implements Serializable {
    private String id;
    private String message;

    public HelloWorldDto() {
        // JPA
    }

    public HelloWorldDto(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }
}