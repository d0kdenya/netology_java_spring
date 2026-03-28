package ru.netology.netology_java_spring.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ConfirmOperationRequest {
    private String operationId;
    private String code;

    public ConfirmOperationRequest() {
    }

}