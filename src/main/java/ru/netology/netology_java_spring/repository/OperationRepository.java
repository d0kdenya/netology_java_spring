package ru.netology.netology_java_spring.repository;

import org.springframework.stereotype.Repository;
import ru.netology.netology_java_spring.model.MoneyTransferOperation;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class OperationRepository {

    private final Map<String, MoneyTransferOperation> operations = new ConcurrentHashMap<>();

    public void save(MoneyTransferOperation operation) {
        operations.put(operation.getOperationId(), operation);
    }

    public Optional<MoneyTransferOperation> findById(String operationId) {
        return Optional.ofNullable(operations.get(operationId));
    }
}