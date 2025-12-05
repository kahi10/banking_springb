package com.example.banking.infrastructure.driving.rest.dto;

import jakarta.validation.constraints.NotBlank;
import com.example.banking.domain.model.Client;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "A client")
public record ClientDTO(
        @Schema(description = "Id", example = "A2576HK7")
        String id,
        @Schema(description = "First name", example = "Dupont")
        @NotBlank(message = "Le firstName est obligatoire")
        String firstName,
        @Schema(description = "Last name", example = "Jean")
        @NotBlank(message = "Le lastName est obligatoire")
        String lastName
) {
    public static ClientDTO fromDomain(Client client) {
        return new ClientDTO(
                client.id().id().toString(),
                client.firstName().value(),
                client.lastName().value()
        );
    }
}