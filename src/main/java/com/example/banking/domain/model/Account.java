package com.example.banking.domain.model;

import java.util.Objects;

import com.github.f4b6a3.ulid.Ulid;

public record Account(
        Id id,
        Client.Id clientId,
        Amount amount,
        Type type,
        Name name
) {
    public Account {
        Objects.requireNonNull(id, "id is required");
        Objects.requireNonNull(clientId, "client id is required");
        Objects.requireNonNull(type, "type is required");
        Objects.requireNonNull(name, "name is required");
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

    public record Name(String value) {
        public Name {
            if (value == null || value.trim().isEmpty()) {
                throw new IllegalArgumentException("Name can not be empty");
            }
            value = value.trim();
        }
    }

    public enum Type {
        COMPTE_COURANT,
        LIVRET_A,
        LDD,
        PEA,
        CTO,
        PEL,
    }
}
