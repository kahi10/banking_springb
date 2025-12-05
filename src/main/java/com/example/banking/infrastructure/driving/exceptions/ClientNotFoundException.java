package com.example.banking.infrastructure.driving.exceptions;

public class ClientNotFoundException extends RuntimeException {
    public ClientNotFoundException(String id) {
        super("Client avec id " + id + " non trouvé");
    }
}
