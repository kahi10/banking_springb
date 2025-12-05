package com.example.banking.domain.port;

import com.example.banking.domain.model.Account;
import com.example.banking.domain.model.Client;

import java.util.List;
import java.util.Optional;

public interface AccountRepository {
    Account save(Account account);

    List<Account> findByClientId(Client.Id clientId);

    Optional<Account> findById(Account.Id accountId);

    boolean isClientExists(Client.Id clientId);
}
