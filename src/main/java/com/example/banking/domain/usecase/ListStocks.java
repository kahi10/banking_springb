package com.example.banking.domain.usecase;

import com.example.banking.domain.model.Stock;
import com.example.banking.domain.port.StockRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListStocks {
    private static final Logger logger = LoggerFactory.getLogger(ListStocks.class);
    private final StockRepository stockRepository;

    public ListStocks(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    public List<Stock> allBySymbol(Stock.Symbol symbol) {
        logger.debug("Listing all stocks by symbol");
        return stockRepository.findBySymbol(symbol);
    }

    public List<Stock> allByIsin(Stock.Isin isin) {
        logger.debug("Listing all stocks by isin");
        return stockRepository.findByIsin(isin);
    }

    public List<Stock> allByName(Stock.Name name) {
        logger.debug("Listing all stocks by name");
        return stockRepository.findByName(name);
    }

    public List<Stock> all() {
        logger.debug("Listing all stocks");
        return stockRepository.findAll();
    }
}
