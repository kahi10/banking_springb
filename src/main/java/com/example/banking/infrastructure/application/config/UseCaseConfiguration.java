package com.example.banking.infrastructure.application.config;

import com.example.banking.domain.port.AccountRepository;
import com.example.banking.domain.port.ClientRepository;
import com.example.banking.domain.port.StockRepository;
import com.example.banking.domain.port.UserRepository;
import com.example.banking.domain.usecase.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class UseCaseConfiguration {
    @Bean
    public ListClients listClientsUseCase(ClientRepository clientRepository) {
        return new ListClients(clientRepository);
    }

    @Bean
    public CreateClient createClientUseCase(ClientRepository clientRepository) {
        return new CreateClient(clientRepository);
    }

    @Bean
    public ListAccounts listAccountsUseCase(AccountRepository accountRepository) {
        return new ListAccounts(accountRepository);
    }

    @Bean
    public CreateAccount createAccountUseCase(AccountRepository accountRepository, ClientRepository clientRepository) {
        return new CreateAccount(accountRepository, clientRepository);
    }

    @Bean
    public CreateUser createUserUseCase(UserRepository userRepository, CreateClient createClient) {
        return new CreateUser(userRepository, createClient);
    }

    @Bean
    public FindUser findUserUseCase(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return new FindUser(userRepository, passwordEncoder);
    }

    @Bean
    public ListStocks listStocksUseCase(StockRepository stockRepository) {
        return new ListStocks(stockRepository);
    }

    @Bean
    public CreateStock createStockUseCase(StockRepository stockRepository) {
        return new CreateStock(stockRepository);
    }
}
