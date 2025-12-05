package com.example.banking.infrastructure.driven.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaStockSpringRepository extends JpaRepository<StockEntity, String> {
    List<StockEntity> findAllBySymbol(String symbol);

    List<StockEntity> findAllByIsin(String isin);

    List<StockEntity> findAllByName(String name);

}
