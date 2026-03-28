package ru.netology.netology_java_spring.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ru.netology.netology_java_spring.dto.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ErrorInputData.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleInputData(ErrorInputData e) {
        return new ErrorResponse(e.getMessage(), 400);
    }

    @ExceptionHandler({ErrorTransfer.class, OperationNotFoundException.class})
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorResponse handleTransferError(RuntimeException e) {
        return new ErrorResponse(e.getMessage(), 500);
    }
}