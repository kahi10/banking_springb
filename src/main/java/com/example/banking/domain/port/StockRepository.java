package com.example.banking.domain.port;

import com.example.banking.domain.model.Stock;

import java.util.List;
import java.util.Optional;

public interface StockRepository {
    Stock save(Stock stock);

    List<Stock> findBySymbol(Stock.Symbol symbol);

    List<Stock> findByIsin(Stock.Isin isin);

    List<Stock> findByName(Stock.Name name);

    Optional<Stock> findById(Stock.Id id);

    List<Stock> findAll();
}
