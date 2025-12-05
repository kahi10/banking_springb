package com.example.banking.infrastructure.driven.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "stocks")
public class StockEntity {
    @Id
    @Column(name = "id", length = 26, nullable = false)
    private String id;

    @Column(name = "symbol", length = 50, nullable = false)
    private String symbol;

    @Column(name = "isin", length = 12, nullable = false)
    private String isin;

    @Column(name = "price", nullable = false)
    private long price;

    @Column(name = "name", length = 100, nullable = false)
    private String name;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public StockEntity() {
    }

    public StockEntity(
            String id,
            String symbol,
            String isin,
            long price,
            String name,
            LocalDateTime updatedAt
    ) {
        this.id = id;
        this.symbol = symbol;
        this.isin = isin;
        this.price = price;
        this.name = name;
        this.updatedAt = updatedAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String getIsin() {
        return isin;
    }

    public void setIsin(String isin) {
        this.isin = isin;
    }

    public long getPrice() {
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
