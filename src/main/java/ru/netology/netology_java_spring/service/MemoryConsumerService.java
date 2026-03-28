package ru.netology.netology_java_spring.service;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MemoryConsumerService {

    private static final Logger logger = LoggerFactory.getLogger(MemoryConsumerService.class);

    private final List<byte[]> memoryStore = new ArrayList<>();

    @PostConstruct
    public void startMemoryConsumption() {
        Thread thread = new Thread(() -> {
            try {
                while (true) {
                    memoryStore.add(new byte[2 * 1024 * 1024]);
                    logger.info("Allocated memory blocks: {}", memoryStore.size());
                    Thread.sleep(1000);
                }
            } catch (OutOfMemoryError e) {
                logger.error("OutOfMemoryError reached");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                logger.error("Memory consumer thread interrupted");
            }
        });

        thread.setDaemon(true);
        thread.setName("memory-consumer-thread");
        thread.start();
    }
}