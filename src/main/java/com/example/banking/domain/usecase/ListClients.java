package com.example.banking.domain.usecase;

import com.example.banking.domain.model.Client;
import com.example.banking.domain.port.ClientRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class ListClients {
    private static final Logger logger = LoggerFactory.getLogger(ListClients.class);
    private final ClientRepository clientRepository;

    public ListClients(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public List<Client> all() {
        logger.debug("Listing all clients");
        return clientRepository.findAll();
    }
}
