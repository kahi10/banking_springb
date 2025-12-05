package com.example.banking.infrastructure.driving.rest;

import com.example.banking.domain.model.Account;
import com.example.banking.domain.model.Account.Name;
import com.example.banking.domain.model.Amount;
import com.example.banking.domain.model.Client;
import com.example.banking.domain.port.AccountRepository;
import com.example.banking.domain.usecase.CreateAccount;
import com.example.banking.domain.usecase.ListAccounts;
import com.example.banking.infrastructure.driving.exceptions.GlobalExceptionHandler;
import com.example.banking.infrastructure.driving.rest.dto.AccountDTO;
import com.example.banking.infrastructure.driving.rest.dto.CreateAccountRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse  ;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

import static com.example.banking.infrastructure.driving.rest.security.JwtTokenService.extractClientId;

@RestController
@RequestMapping("/api/clients/accounts")
public class AccountController {
    private static final Logger logger = LoggerFactory.getLogger(AccountController.class);
    private final ListAccounts listAccounts;
    private final CreateAccount createAccount;

    public AccountController(ListAccounts listAccounts, CreateAccount createAccount) {
        this.listAccounts = listAccounts;
        this.createAccount = createAccount;
    }

    @GetMapping
    public List<AccountDTO> list() {
        Client.Id clientId = extractClientId();
        logger.info("Appel GET /clients/accounts for {}", clientId);
        var accounts = listAccounts.allByClient(clientId);
        return accounts.stream().map(AccountDTO::fromDomain).toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountDTO create(@RequestBody @Valid CreateAccountRequest request) {
        Client.Id clientId = extractClientId();
        logger.info("Creating new account");
        Account saved = this.createAccount.create(
                clientId,
                new Amount(request.amountCents()),
                Account.Type.valueOf(request.type()),
                new Name(request.name())
        );
        return AccountDTO.fromDomain(saved);
    }
}
