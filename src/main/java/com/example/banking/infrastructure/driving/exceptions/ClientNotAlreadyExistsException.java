package com.example.banking.infrastructure.driving.exceptions;

import com.example.banking.domain.model.Account;
import com.example.banking.domain.model.Client;

public class ClientNotAlreadyExistsException extends RuntimeException {
    public ClientNotAlreadyExistsException(Client.Id clientId) {
        super("Client not exists {" + clientId.id().toString() + "}");
    }
}
