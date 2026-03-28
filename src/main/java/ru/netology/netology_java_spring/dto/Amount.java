package ru.netology.netology_java_spring.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Amount {
    private Integer value;
    private String currency;

    public Amount() {
    }

    public Amount(Integer value, String currency) {
        this.value = value;
        this.currency = currency;
    }

}