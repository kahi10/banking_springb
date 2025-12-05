package com.example.banking.domain.model;

import com.github.f4b6a3.ulid.Ulid;

import java.time.LocalDateTime;
import java.util.Objects;

public record Stock(
        Id id,
        Symbol symbol,
        Isin isin,
        Price price,
        Name name,
        UpdatedAt updatedAt
) {
    public Stock {
        Objects.requireNonNull(id, "id is required");
        Objects.requireNonNull(symbol, "symbol is required");
        Objects.requireNonNull(isin, "isin is required");
        Objects.requireNonNull(price, "price is required");
        Objects.requireNonNull(name, "name is required");
        Objects.requireNonNull(updatedAt, "updatedAt is required");
    }

    public record Id(Ulid id) {
        public Id() {
            this(Ulid.fast());
        }
        public Id {
            if (id == null) {
                throw new IllegalArgumentException("id can't be empty");
            }
        }
        public static Id from(String ulid) {
            return new Id(Ulid.from(ulid));
        }
    }

    public record Symbol(String value) {
        public Symbol {
            if (value == null || value.trim().isEmpty()) {
                throw new IllegalArgumentException("Symbol cannot be null or blank");
            }
            value = value.trim();
        }
    }

    public record Isin(String value) {
        public Isin {
            if (value == null || value.trim().isEmpty()) {
                throw new IllegalArgumentException("Isin cannot be null or blank");
            }
            value = value.trim();
        }
    }

    public record Price(long value) {
        public Price {
            if (value < 0) {
                throw new IllegalArgumentException("Price cannot be negative");
            }
        }
        public static Price fromCents(long cents) { return new Price(cents); }
    }

    public record Name(String value) {
        public Name {
            if (value == null || value.trim().isEmpty()) {
                throw new IllegalArgumentException("Name can not be empty");
            }
            value = value.trim();
        }
    }

    public record UpdatedAt(LocalDateTime value) {
        public UpdatedAt {
            if (value == null) {
                throw new IllegalArgumentException("updatedAt cannot be null");
            }
        }

        public static UpdatedAt fromString(String value) {
            return new UpdatedAt(LocalDateTime.parse(value));
        }
    }
}
