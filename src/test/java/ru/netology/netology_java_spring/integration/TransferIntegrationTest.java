package ru.netology.netology_java_spring.integration;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.utility.DockerImageName;
import ru.netology.netology_java_spring.dto.Amount;
import ru.netology.netology_java_spring.dto.OperationResponse;
import ru.netology.netology_java_spring.dto.TransferRequest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class TransferIntegrationTest {

    @Test
    void shouldTransferMoney() {
        try (GenericContainer<?> app = new GenericContainer<>(DockerImageName.parse("spring-app"))
                .withExposedPorts(8080)) {

            app.start();

            TestRestTemplate restTemplate = new TestRestTemplate();

            TransferRequest request = new TransferRequest();
            request.setCardFromNumber("1111222233334444");
            request.setCardFromValidTill("12/30");
            request.setCardFromCVV("123");
            request.setCardToNumber("5555666677778888");
            request.setAmount(new Amount(10000, "RUR"));

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<TransferRequest> entity = new HttpEntity<>(request, headers);

            ResponseEntity<OperationResponse> response = restTemplate.postForEntity(
                    "http://localhost:" + app.getMappedPort(8080) + "/transfer",
                    entity,
                    OperationResponse.class
            );

            assertEquals(HttpStatus.OK, response.getStatusCode());
            assertNotNull(response.getBody());
            assertNotNull(response.getBody().getOperationId());
        }
    }
}