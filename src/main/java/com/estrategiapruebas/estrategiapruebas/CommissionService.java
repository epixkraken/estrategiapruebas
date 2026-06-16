package com.estrategiapruebas.estrategiapruebas;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CommissionService {
    public BigDecimal calculateCommission(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El monto no puede ser negativo o nulo");
        }
        
        BigDecimal rate = amount.compareTo(new BigDecimal("1000.00")) <= 0 
                ? new BigDecimal("0.10") 
                : new BigDecimal("0.05");
                
        return amount.multiply(rate).setScale(2, RoundingMode.HALF_UP);
    }
}