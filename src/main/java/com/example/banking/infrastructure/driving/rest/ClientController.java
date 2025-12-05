package com.example.banking.infrastructure.driving.rest;

import com.example.banking.domain.model.Client;
import com.example.banking.domain.model.Client.Name;
import com.example.banking.domain.port.ClientRepository;
import com.example.banking.domain.usecase.CreateClient;
import com.example.banking.domain.usecase.ListClients;
import com.example.banking.infrastructure.driving.rest.dto.AccountDTO;
import com.example.banking.infrastructure.driving.rest.dto.ClientDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse  ;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/clients")
public class ClientController {
    private static final Logger logger = LoggerFactory.getLogger(ClientController.class);
    private final ListClients listClients;
    private final CreateClient createClient;

    public ClientController(ClientRepository clientRepository) {
        this.listClients = new ListClients(clientRepository);
        this.createClient = new CreateClient(clientRepository);
    }

    @GetMapping
    @Operation(summary = "List all clients")
    @ApiResponse(responseCode = "200", description = "Liste     clients")
    public List<ClientDTO> all() {
        // Ici récupération de tous les clients depuis la base
        logger.info("Listing all clients");
        return this.listClients.all().stream().map(ClientDTO::fromDomain).toList();
    }

    @PostMapping
    @Operation(summary = "Create a client")
    @ApiResponse(responseCode = "201", description = "Client created")
    @ApiResponse(responseCode = "400", description = "Invalid data")
    @ApiResponse(responseCode = "409", description = "Client already exists")
    @ResponseStatus(HttpStatus.CREATED)
    public ClientDTO create(
            @RequestBody @Valid ClientDTO dto
    ) {
        logger.info("Creating new client");
        Client created = this.createClient.create(new Name(dto.firstName()), new Name(dto.lastName()));
        return ClientDTO.fromDomain(created);
    }
}
