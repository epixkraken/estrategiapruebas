package com.estrategiapruebas.estrategiapruebas;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class CommissionServiceTest {

    private final CommissionService commissionService = new CommissionService();

    @Test
    void shouldCalculateTenPercentForTier1Boundary() {
        BigDecimal result = commissionService.calculateCommission(new BigDecimal("1000.00"));
        assertEquals(new BigDecimal("100.00"), result);
    }

    @Test
    void shouldCalculateFivePercentForTier2Boundary() {
        BigDecimal result = commissionService.calculateCommission(new BigDecimal("1000.01"));
        assertEquals(new BigDecimal("50.00"), result);
    }
    
    @Test
    void shouldRoundUpProperly() {
        BigDecimal result = commissionService.calculateCommission(new BigDecimal("99.99")); 
        assertEquals(new BigDecimal("10.00"), result);
    }
}