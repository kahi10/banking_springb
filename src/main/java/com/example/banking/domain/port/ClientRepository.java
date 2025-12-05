package com.example.banking.domain.port;

import com.example.banking.domain.model.Client;
import com.example.banking.domain.model.Client.Name;

import java.util.List;

public interface ClientRepository {
    List<Client> findAll();

    Client add(Client client);

    boolean existsBy(Name lastName, Name firstName);
    boolean existsBy(Client.Id clientId);
}
