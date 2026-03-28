package ru.netology.netology_java_spring.controller;

import org.springframework.web.bind.annotation.*;
import ru.netology.netology_java_spring.dto.ConfirmOperationRequest;
import ru.netology.netology_java_spring.dto.OperationResponse;
import ru.netology.netology_java_spring.dto.TransferRequest;
import ru.netology.netology_java_spring.service.TransferService;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "http://localhost:3000")
public class TransferController {

    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping("transfer")
    public OperationResponse transfer(@RequestBody TransferRequest request) {
        return transferService.transfer(request);
    }

    @PostMapping("confirmOperation")
    public OperationResponse confirmOperation(@RequestBody ConfirmOperationRequest request) {
        return transferService.confirmOperation(request);
    }
}