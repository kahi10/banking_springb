package com.example.banking.infrastructure.driven.jpa;

import com.example.banking.domain.model.Account;
import jakarta.persistence.*;

@Entity
@Table(name = "accounts")
public class AccountEntity {
    @Id
    @Column(name = "id", length = 26, nullable = false)
    private String id;

    @Column(name = "client_id", nullable = false, length = 26)
    private String clientId;

    @Column(name = "amount_cents", nullable = false)
    private long amountCents;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    private Account.Type type;

    @Column(nullable = false)
    private String name;

    public AccountEntity() {
    }

    public AccountEntity(String id, String clientId, long amountCents, Account.Type type, String name) {
        this.id = id;
        this.clientId = clientId;
        this.amountCents = amountCents;
        this.type = type;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public long getAmountCents() {
        return amountCents;
    }

    public void setAmountCents(long amountCents) {
        this.amountCents = amountCents;
    }

    public Account.Type getType() {
        return type;
    }

    public void setType(Account.Type type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
