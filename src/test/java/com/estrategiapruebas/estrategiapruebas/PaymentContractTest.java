package com.estrategiapruebas.estrategiapruebas;

import au.com.dius.pact.consumer.dsl.PactDslWithProvider;
import au.com.dius.pact.consumer.junit5.PactConsumerTestExt;
import au.com.dius.pact.consumer.junit5.PactTestFor;
import au.com.dius.pact.core.model.V4Pact;
import au.com.dius.pact.core.model.annotations.Pact;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(PactConsumerTestExt.class)
@PactTestFor(providerName = "PaymentProvider")
public class PaymentContractTest {

    @Pact(consumer = "PaymentConsumer")
    public V4Pact createPact(PactDslWithProvider builder) {
        return builder
            .given("payment system is available")
            .uponReceiving("a valid authorization request")
                .path("/payments/authorize")
                .method("POST")
                .headers("Content-Type", "application/json")
                .body("{\"accountId\": \"12345\", \"amount\": 50.00}")
            .willRespondWith()
                .status(200)
                .body("{\"status\": \"AUTHORIZED\", \"transactionId\": \"abc-123\"}")
            .toPact(V4Pact.class);
    }

   @Test
    @PactTestFor(pactMethod = "createPact")
    void testPaymentAuthorization(au.com.dius.pact.consumer.MockServer mockServer) {
        RestTemplate restTemplate = new RestTemplate();
        String url = mockServer.getUrl() + "/payments/authorize";
        
        // EL FIX: Le decimos explícitamente a Spring que el texto va en formato JSON
        org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
        headers.setContentType(org.springframework.http.MediaType.APPLICATION_JSON);
        
        org.springframework.http.HttpEntity<String> request = new org.springframework.http.HttpEntity<>(
            "{\"accountId\": \"12345\", \"amount\": 50.00}", 
            headers
        );

        // Hacemos la petición HTTP enviando el request con los headers correctos
        ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);

        // Verificamos que el estado sea 200 OK y devuelva lo esperado
        assertEquals(200, response.getStatusCode().value());
        assertEquals("{\"status\": \"AUTHORIZED\", \"transactionId\": \"abc-123\"}", response.getBody());
    }
}