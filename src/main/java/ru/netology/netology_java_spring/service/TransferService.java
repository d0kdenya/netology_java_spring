package ru.netology.netology_java_spring.service;

import org.springframework.stereotype.Service;
import ru.netology.netology_java_spring.dto.ConfirmOperationRequest;
import ru.netology.netology_java_spring.dto.OperationResponse;
import ru.netology.netology_java_spring.dto.TransferRequest;
import ru.netology.netology_java_spring.exception.ErrorInputData;
import ru.netology.netology_java_spring.exception.ErrorTransfer;
import ru.netology.netology_java_spring.exception.OperationNotFoundException;
import ru.netology.netology_java_spring.model.Card;
import ru.netology.netology_java_spring.model.MoneyTransferOperation;
import ru.netology.netology_java_spring.model.OperationStatus;
import ru.netology.netology_java_spring.repository.CardRepository;
import ru.netology.netology_java_spring.repository.OperationRepository;
import ru.netology.netology_java_spring.util.CommissionCalculator;

import java.util.UUID;

@Service
public class TransferService {

    private final CardRepository cardRepository;
    private final OperationRepository operationRepository;
    private final TransferLogService transferLogService;

    public TransferService(CardRepository cardRepository,
                           OperationRepository operationRepository,
                           TransferLogService transferLogService) {
        this.cardRepository = cardRepository;
        this.operationRepository = operationRepository;
        this.transferLogService = transferLogService;
    }

    public OperationResponse transfer(TransferRequest request) {
        validateTransferRequest(request);

        Card cardFrom = cardRepository.findByNumber(request.getCardFromNumber())
                .orElseThrow(() -> new ErrorInputData("Card from not found"));

        Card cardTo = cardRepository.findByNumber(request.getCardToNumber())
                .orElseThrow(() -> new ErrorInputData("Card to not found"));

        if (!cardFrom.getValidTill().equals(request.getCardFromValidTill())) {
            throw new ErrorInputData("Invalid card expiration date");
        }

        if (!cardFrom.getCvv().equals(request.getCardFromCVV())) {
            throw new ErrorInputData("Invalid CVV");
        }

        int amount = request.getAmount().getValue();
        int commission = CommissionCalculator.calculateCommission(amount);
        int totalDebit = amount + commission;

        if (cardFrom.getBalanceValue() < totalDebit) {
            throw new ErrorTransfer("Insufficient funds");
        }

        String operationId = UUID.randomUUID().toString();

        MoneyTransferOperation operation = new MoneyTransferOperation(
                operationId,
                cardFrom.getNumber(),
                cardTo.getNumber(),
                amount,
                commission,
                OperationStatus.CREATED
        );

        operationRepository.save(operation);

        transferLogService.log(
                cardFrom.getNumber(),
                cardTo.getNumber(),
                amount,
                commission,
                "CREATED"
        );

        return new OperationResponse(operationId);
    }

    public OperationResponse confirmOperation(ConfirmOperationRequest request) {
        if (request == null || isBlank(request.getOperationId()) || isBlank(request.getCode())) {
            throw new ErrorInputData("Invalid confirmation request");
        }

        MoneyTransferOperation operation = operationRepository.findById(request.getOperationId())
                .orElseThrow(() -> new OperationNotFoundException("Operation not found"));

        if (!"0000".equals(request.getCode())) {
            operation.setStatus(OperationStatus.FAILED);
            transferLogService.log(
                    operation.getCardFromNumber(),
                    operation.getCardToNumber(),
                    operation.getAmount(),
                    operation.getCommission(),
                    "FAILED: invalid confirmation code"
            );
            throw new ErrorTransfer("Invalid confirmation code");
        }

        Card cardFrom = cardRepository.findByNumber(operation.getCardFromNumber())
                .orElseThrow(() -> new ErrorTransfer("Card from not found during confirmation"));

        Card cardTo = cardRepository.findByNumber(operation.getCardToNumber())
                .orElseThrow(() -> new ErrorTransfer("Card to not found during confirmation"));

        int totalDebit = operation.getAmount() + operation.getCommission();

        if (cardFrom.getBalanceValue() < totalDebit) {
            operation.setStatus(OperationStatus.FAILED);
            transferLogService.log(
                    operation.getCardFromNumber(),
                    operation.getCardToNumber(),
                    operation.getAmount(),
                    operation.getCommission(),
                    "FAILED: insufficient funds at confirmation"
            );
            throw new ErrorTransfer("Insufficient funds during confirmation");
        }

        cardFrom.debit(totalDebit);
        cardTo.credit(operation.getAmount());
        operation.setStatus(OperationStatus.CONFIRMED);

        transferLogService.log(
                operation.getCardFromNumber(),
                operation.getCardToNumber(),
                operation.getAmount(),
                operation.getCommission(),
                "CONFIRMED"
        );

        return new OperationResponse(operation.getOperationId());
    }

    private void validateTransferRequest(TransferRequest request) {
        if (request == null
                || isBlank(request.getCardFromNumber())
                || isBlank(request.getCardFromValidTill())
                || isBlank(request.getCardFromCVV())
                || isBlank(request.getCardToNumber())
                || request.getAmount() == null
                || request.getAmount().getValue() == null
                || request.getAmount().getValue() <= 0
                || isBlank(request.getAmount().getCurrency())) {
            throw new ErrorInputData("Invalid transfer request");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}