package ru.netology.netology_java_spring.service;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class TransferLogService {

    private static final Path LOG_FILE = Path.of("transfer.log");
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public synchronized void log(String cardFrom,
                                 String cardTo,
                                 int amount,
                                 int commission,
                                 String result) {
        String line = String.format(
                "%s | from=%s | to=%s | amount=%d | commission=%d | result=%s%n",
                LocalDateTime.now().format(FORMATTER),
                cardFrom,
                cardTo,
                amount,
                commission,
                result
        );

        try {
            Files.writeString(
                    LOG_FILE,
                    line,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            throw new RuntimeException("Failed to write transfer log", e);
        }
    }
}