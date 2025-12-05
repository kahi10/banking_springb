package com.example.banking.domain.usecase;

import com.example.banking.domain.model.Stock;
import com.example.banking.domain.port.StockRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CreateStock {
    private static final Logger logger = LoggerFactory.getLogger(CreateStock.class);
    private final StockRepository stockRepository;

    public CreateStock(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    public Stock create(
            Stock.Symbol symbol,
            Stock.Isin isin,
            Stock.Price price,
            Stock.Name name,
            Stock.UpdatedAt updatedAt
    ) {
        Stock stock = new Stock(new Stock.Id(), symbol, isin, price, name, updatedAt);
        Stock saved = stockRepository.save(stock);
        logger.debug("Created stock for {} (ISIN : {})", saved.name(), saved.isin());
        return saved;
    }
}
