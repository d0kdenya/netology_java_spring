package ru.netology.netology_java_spring.controllers;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MetricsController {

    private final Counter customCounter;

    public MetricsController(MeterRegistry meterRegistry) {
        this.customCounter = Counter.builder("custom_endpoint_calls_total")
                .description("Total number of custom endpoint calls")
                .register(meterRegistry);
    }

    @GetMapping("/api/ok")
    public String ok() {
        return "OK";
    }

    @GetMapping("/api/not-found")
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String notFound() {
        return "Not Found";
    }

    @GetMapping("/api/error")
    public String error() {
        throw new RuntimeException("Internal server error");
    }

    @GetMapping("/api/custom")
    public String custom() {
        customCounter.increment();
        return "Custom metric incremented";
    }
}