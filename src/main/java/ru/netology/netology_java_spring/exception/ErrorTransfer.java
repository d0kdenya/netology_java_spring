package ru.netology.netology_java_spring.exception;

public class ErrorTransfer extends RuntimeException {
    public ErrorTransfer(String message) {
        super(message);
    }
}