package com.example.banking.domain.model;

import com.github.f4b6a3.ulid.Ulid;

import java.util.Objects;

public record User(Id id, Login login, Password password, Client.Id clientId) {
    public User {
        Objects.requireNonNull(id, "id is required");
        Objects.requireNonNull(clientId, "clientId is required");
        Objects.requireNonNull(login, "login is required");
        Objects.requireNonNull(password, "password is required");
    }

    public record Login(String value) {
        public Login {
            if (value == null || value.isBlank()) {
                throw new IllegalArgumentException("Login cannot be null or blank");
            }
            value = value.toLowerCase();
        }
    }

    public record Password(String value) {
        public Password {
            if (value == null || value.isBlank()) {
                throw new IllegalArgumentException("Password cannot be null or blank");
            }
        }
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
        public static User.Id from(String ulid) {
            return new User.Id(Ulid.from(ulid));
        }
    }
}
