package ru.netology.netology_java_spring.model;

import lombok.Getter;
import lombok.Setter;

@Getter
public class MoneyTransferOperation {
    private final String operationId;
    private final String cardFromNumber;
    private final String cardToNumber;
    private final int amount;
    private final int commission;
    @Setter
    private OperationStatus status;

    public MoneyTransferOperation(String operationId,
                                  String cardFromNumber,
                                  String cardToNumber,
                                  int amount,
                                  int commission,
                                  OperationStatus status) {
        this.operationId = operationId;
        this.cardFromNumber = cardFromNumber;
        this.cardToNumber = cardToNumber;
        this.amount = amount;
        this.commission = commission;
        this.status = status;
    }

}