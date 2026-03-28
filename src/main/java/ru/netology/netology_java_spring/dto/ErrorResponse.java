package ru.netology.netology_java_spring.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ErrorResponse {
    private String message;
    private int id;

    public ErrorResponse() {
    }

    public ErrorResponse(String message, int id) {
        this.message = message;
        this.id = id;
    }

}