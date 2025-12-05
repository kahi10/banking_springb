package com.example.banking.infrastructure.driving.exceptions;

import com.example.banking.domain.model.Client;

public class ClientAlreadyExistsException extends RuntimeException {
    public ClientAlreadyExistsException(Client.Name firstName, Client.Name lastName) {
        super("Client already exists: " + firstName + " " + lastName);
    }
}
