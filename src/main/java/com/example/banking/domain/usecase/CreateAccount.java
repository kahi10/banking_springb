package com.example.banking.domain.usecase;

import com.example.banking.domain.model.Account;
import com.example.banking.domain.model.Account.Name;
import com.example.banking.domain.model.Amount;
import com.example.banking.domain.model.Client;
import com.example.banking.domain.port.AccountRepository;
import com.example.banking.domain.port.ClientRepository;
import com.github.f4b6a3.ulid.Ulid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.example.banking.infrastructure.driving.exceptions.ClientNotAlreadyExistsException;

public class CreateAccount {
    private static final Logger logger = LoggerFactory.getLogger(ListAccounts.class);
    private final AccountRepository accountRepository;
    private final ClientRepository clientRepository;

    public CreateAccount(AccountRepository accountRepository, ClientRepository clientRepository) {
        this.accountRepository = accountRepository;
        this.clientRepository = clientRepository;
    }

    public Account create(Client.Id clientId, Amount amount, Account.Type type, Name name) {
        if (!this.clientRepository.existsBy(clientId)) {
            throw new ClientNotAlreadyExistsException(clientId);
        }
        Account account = new Account(new Account.Id(), clientId, amount, type, name);
        Account saved = accountRepository.save(account);
        logger.debug("Created account for {} of type {}", saved.clientId(), saved.type());
        return saved;
    }
}
