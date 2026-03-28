package ru.netology.netology_java_spring.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.netology_java_spring.dto.Amount;
import ru.netology.netology_java_spring.dto.ConfirmOperationRequest;
import ru.netology.netology_java_spring.dto.OperationResponse;
import ru.netology.netology_java_spring.dto.TransferRequest;
import ru.netology.netology_java_spring.exception.ErrorInputData;
import ru.netology.netology_java_spring.model.Card;
import ru.netology.netology_java_spring.model.MoneyTransferOperation;
import ru.netology.netology_java_spring.model.OperationStatus;
import ru.netology.netology_java_spring.repository.CardRepository;
import ru.netology.netology_java_spring.repository.OperationRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TransferServiceTest {

    private CardRepository cardRepository;
    private OperationRepository operationRepository;
    private TransferLogService transferLogService;
    private TransferService transferService;

    @BeforeEach
    void setUp() {
        cardRepository = mock(CardRepository.class);
        operationRepository = mock(OperationRepository.class);
        transferLogService = mock(TransferLogService.class);
        transferService = new TransferService(cardRepository, operationRepository, transferLogService);
    }

    @Test
    void shouldCreateOperationWhenTransferIsValid() {
        TransferRequest request = new TransferRequest();
        request.setCardFromNumber("1111222233334444");
        request.setCardFromValidTill("12/30");
        request.setCardFromCVV("123");
        request.setCardToNumber("5555666677778888");
        request.setAmount(new Amount(10000, "RUR"));

        Card cardFrom = new Card("1111222233334444", "12/30", "123", 100_000);
        Card cardTo = new Card("5555666677778888", "11/29", "456", 50_000);

        when(cardRepository.findByNumber("1111222233334444")).thenReturn(Optional.of(cardFrom));
        when(cardRepository.findByNumber("5555666677778888")).thenReturn(Optional.of(cardTo));

        OperationResponse response = transferService.transfer(request);

        assertNotNull(response);
        assertNotNull(response.getOperationId());
        verify(operationRepository, times(1)).save(any(MoneyTransferOperation.class));
        verify(transferLogService, times(1)).log(anyString(), anyString(), anyInt(), anyInt(), eq("CREATED"));
    }

    @Test
    void shouldThrowErrorInputDataWhenRequestIsInvalid() {
        TransferRequest request = new TransferRequest();

        assertThrows(ErrorInputData.class, () -> transferService.transfer(request));
    }

    @Test
    void shouldConfirmOperation() {
        ConfirmOperationRequest request = new ConfirmOperationRequest();
        request.setOperationId("op-1");
        request.setCode("0000");

        Card cardFrom = new Card("1111222233334444", "12/30", "123", 100_000);
        Card cardTo = new Card("5555666677778888", "11/29", "456", 50_000);

        MoneyTransferOperation operation = new MoneyTransferOperation(
                "op-1",
                "1111222233334444",
                "5555666677778888",
                10000,
                100,
                OperationStatus.CREATED
        );

        when(operationRepository.findById("op-1")).thenReturn(Optional.of(operation));
        when(cardRepository.findByNumber("1111222233334444")).thenReturn(Optional.of(cardFrom));
        when(cardRepository.findByNumber("5555666677778888")).thenReturn(Optional.of(cardTo));

        OperationResponse response = transferService.confirmOperation(request);

        assertEquals("op-1", response.getOperationId());
        assertEquals(OperationStatus.CONFIRMED, operation.getStatus());
        verify(transferLogService, times(1)).log(anyString(), anyString(), anyInt(), anyInt(), eq("CONFIRMED"));
    }
}