package com.example.banking.domain.model;

import java.util.Objects;

import com.github.f4b6a3.ulid.Ulid;

public record Client(Id id, Name firstName, Name lastName) {
    public Client {
        Objects.requireNonNull(id, "id is required");
        Objects.requireNonNull(lastName, "lastName is required");
        Objects.requireNonNull(firstName, "firstName is required");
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
        public static Client.Id from(String ulid) {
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
}
