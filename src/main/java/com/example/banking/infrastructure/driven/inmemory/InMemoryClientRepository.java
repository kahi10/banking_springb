/*
package com.example.banking.infrastructure.driven.inmemory;

import com.example.banking.domain.model.Client;
import com.example.banking.domain.model.Client.Id;
import com.example.banking.domain.model.Client.Name;
import com.example.banking.domain.port.ClientRepository;
import com.github.f4b6a3.ulid.Ulid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InMemoryClientRepository implements ClientRepository {
    private static final Logger logger = LoggerFactory.getLogger(InMemoryClientRepository.class);
    private final List<Client> clients;

    public InMemoryClientRepository() {
        clients = new ArrayList<>();
        clients.add(new Client(new Id(Ulid.fast()), new Name("Nicolas"), new Name("Dupont")));
        clients.add(new Client(new Id(Ulid.fast()), new Name("Martin"), new Name("Martin")));
        logger.debug("Repository initialized with {} clients", clients.size());
    }

    @Override
    public List<Client> findAll() {
        logger.debug("Find all clients");
        return clients;
    }

    @Override
    public Client add(Client client) {
        Client toStore = client;
        if (toStore.id() == null) {
            toStore = new Client(new Id(Ulid.fast()), client.firstName(), client.lastName());
        }
        this.clients.add(toStore);
        logger.debug("Stored Client {} {} with id {} ", toStore.firstName(), toStore.lastName(), toStore.id());
        return toStore;
    }

    @Override
    public boolean existsBy(Name lastName, Name firstName) {
        // Problème au niveau de cette methode
        return clients.stream().anyMatch(
                c -> c.lastName().value().equalsIgnoreCase(lastName.value()) &&
                        c.firstName().value().equalsIgnoreCase(firstName.value()));
    }
}
*/
