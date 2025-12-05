package com.example.banking.domain.usecase;

import com.example.banking.domain.model.Account;
import com.example.banking.domain.model.Client;
import com.example.banking.domain.port.AccountRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListAccounts {
    private static final Logger logger = LoggerFactory.getLogger(ListAccounts.class);
    private final AccountRepository accountRepository;

    public ListAccounts(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }
    public List<Account> allByClient(Client.Id clientId) {
        logger.debug("Listing all clients");
        return accountRepository.findByClientId(clientId);
    }
}