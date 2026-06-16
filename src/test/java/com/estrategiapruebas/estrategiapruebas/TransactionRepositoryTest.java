package com.estrategiapruebas.estrategiapruebas;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@Testcontainers
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class TransactionRepositoryTest {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15-alpine");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private TransactionRepository repository;

    @Test
    void shouldFindTransactionsWithinDateRange() {
        // 1. Arrange: Guardamos transacciones en diferentes fechas
        LocalDateTime hoy = LocalDateTime.now();
        repository.save(new Transaction(hoy.minusDays(5))); // Hace 5 días (Fuera del rango)
        repository.save(new Transaction(hoy.minusDays(2))); // Hace 2 días (Dentro del rango)
        repository.save(new Transaction(hoy));              // Hoy (Fuera del rango)

        // 2. Act: Buscamos entre hace 3 días y ayer
        List<Transaction> resultados = repository.findByCreatedAtBetween(
            hoy.minusDays(3), 
            hoy.minusDays(1)
        );

        // 3. Assert: Solo debería traer 1 transacción (la de hace 2 días)
        assertEquals(1, resultados.size());
    }
}