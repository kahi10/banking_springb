package com.example.banking.domain.usecase;

import com.example.banking.domain.model.Client;
import com.example.banking.domain.model.Client.Name;
import com.example.banking.domain.port.ClientRepository;
import com.github.f4b6a3.ulid.Ulid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.example.banking.infrastructure.driving.exceptions.ClientAlreadyExistsException;
import org.springframework.stereotype.Service;

@Service
public class CreateClient {
    private static final Logger logger = LoggerFactory.getLogger(ListClients.class);
    private final ClientRepository clientRepository;

    public CreateClient(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Client create(Name firstName, Name lastName) {
        if (this.clientRepository.existsBy(firstName, lastName)) {
            logger.info("In if");
            throw new ClientAlreadyExistsException(firstName, lastName);
        }
        Client client = new Client(new Client.Id(Ulid.fast()), firstName, lastName);
        Client saved = clientRepository.add(client);
        logger.debug("Created client {} {} with id {}", saved.firstName(), saved.lastName(), saved.id());
        return saved;
    }
}
