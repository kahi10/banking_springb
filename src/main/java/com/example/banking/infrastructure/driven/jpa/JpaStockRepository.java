package com.example.banking.infrastructure.driven.jpa;

import com.example.banking.domain.model.Account;
import com.example.banking.domain.model.Amount;
import com.example.banking.domain.model.Client;
import com.example.banking.domain.model.Stock;
import com.example.banking.domain.port.StockRepository;
import com.github.f4b6a3.ulid.Ulid;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaStockRepository implements StockRepository {

    private final JpaStockSpringRepository springRepository;

    public JpaStockRepository(JpaStockSpringRepository springRepository) {
        this.springRepository = springRepository;
    }

    @Override
    public Stock save(Stock stock) {
        StockEntity saved = springRepository.save(toEntity(stock));
        return toDomain(saved);
    }

    @Override
    public List<Stock> findBySymbol(Stock.Symbol symbol) {
        return springRepository.findAllBySymbol(symbol.value())
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public List<Stock> findByIsin(Stock.Isin isin) {
        return springRepository.findAllByIsin(isin.value())
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public List<Stock> findByName(Stock.Name name) {
        return springRepository.findAllByName(name.value())
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public Optional<Stock> findById(Stock.Id id) {
        return springRepository.findById(id.toString())
                .stream()
                .map(this::toDomain)
                .findFirst();
    }

    @Override
    public List<Stock> findAll() {
        return springRepository.findAll()
                .stream()
                .map(this::toDomain)
                .toList();
    }

    private Stock toDomain(StockEntity entity) {
        return new Stock(
                new Stock.Id(Ulid.from(entity.getId())),
                new Stock.Symbol(entity.getSymbol()),
                new Stock.Isin(entity.getIsin()),
                new Stock.Price(entity.getPrice()),
                new Stock.Name(entity.getName()),
                new Stock.UpdatedAt(entity.getUpdatedAt())
        );
    }

    private StockEntity toEntity(Stock stock) {
        StockEntity entity = new StockEntity();
        entity.setId(stock.id().id().toString());
        entity.setSymbol(stock.symbol().value());
        entity.setIsin(stock.isin().value());
        entity.setPrice(stock.price().value());
        entity.setName(stock.name().value());
        entity.setUpdatedAt(stock.updatedAt().value());
        return entity;
    }
}
