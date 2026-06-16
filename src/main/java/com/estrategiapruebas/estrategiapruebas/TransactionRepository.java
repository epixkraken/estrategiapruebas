package com.estrategiapruebas.estrategiapruebas;

import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    // Esto genera automáticamente la consulta SQL para buscar entre dos fechas
    List<Transaction> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);
}