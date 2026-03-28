package ru.netology.netology_java_spring.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class OperationResponse {
    private String operationId;

    public OperationResponse() {
    }

    public OperationResponse(String operationId) {
        this.operationId = operationId;
    }

}