package com.example.banking.infrastructure.driven.jpa;

import com.example.banking.domain.model.Account;
import com.example.banking.domain.model.Amount;
import com.example.banking.domain.model.Client;
import com.example.banking.domain.port.AccountRepository;
import com.github.f4b6a3.ulid.Ulid;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaAccountRepository implements AccountRepository {

    private final JpaAccountSpringRepository springRepository;

    public JpaAccountRepository(JpaAccountSpringRepository springRepository) {
        this.springRepository = springRepository;
    }

    @Override
    public Account save(Account account) {
        AccountEntity saved = springRepository.save(toEntity(account));
        return toDomain(saved);
    }

    @Override
    public List<Account> findByClientId(Client.Id clientId) {
        return springRepository.findByClientId(clientId.id().toString())
            .stream()
            .map(this::toDomain)
            .toList();
    }

    @Override
    public Optional<Account> findById(Account.Id accountId) {
        return springRepository.findById(accountId.toString())
                .stream()
                .map(this::toDomain)
                .findFirst();
    }

    @Override
    public boolean isClientExists(Client.Id clientId) {
        return springRepository.existsByClientId(clientId.id().toString());
    }

    private Account toDomain(AccountEntity entity) {
        return new Account(
            new Account.Id(Ulid.from(entity.getId())),
            new Client.Id(Ulid.from(entity.getClientId())),
            new Amount(entity.getAmountCents()),
            entity.getType(),
            new Account.Name(entity.getName())
        );
    }

    private AccountEntity toEntity(Account account) {
        AccountEntity entity = new AccountEntity();
        entity.setId(account.id().id().toString());
        entity.setClientId(account.clientId().id().toString());
        entity.setAmountCents(account.amount().value());
        entity.setType(account.type());
        entity.setName(account.name().value());
        return entity;
    }
}
