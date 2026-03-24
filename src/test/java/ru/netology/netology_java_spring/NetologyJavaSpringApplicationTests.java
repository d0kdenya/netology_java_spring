package ru.netology.netology_java_spring;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;
import org.testcontainers.containers.GenericContainer;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class NetologyJavaSpringApplicationTests {

    private static final TestRestTemplate restTemplate = new TestRestTemplate();

    private static final GenericContainer<?> devapp =
            new GenericContainer<>("devapp")
                    .withExposedPorts(8080);

    private static final GenericContainer<?> prodapp =
            new GenericContainer<>("prodapp")
                    .withExposedPorts(8081);

    @BeforeAll
    static void setUp() {
        devapp.start();
        prodapp.start();
    }

    @Test
    void testDevProfile() {
        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:" + devapp.getMappedPort(8080) + "/profile",
                String.class
        );

        assertEquals("Current profile is dev", response.getBody());
    }

    @Test
    void testProdProfile() {
        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:" + prodapp.getMappedPort(8081) + "/profile",
                String.class
        );

        assertEquals("Current profile is production", response.getBody());
    }
}