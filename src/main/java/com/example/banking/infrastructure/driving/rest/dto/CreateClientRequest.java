package com.example.banking.infrastructure.driving.rest.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateClientRequest(
        @NotBlank(message = "Le prénom ne doit pas être vide")
        String firstName,

        @NotBlank(message = "Le nom ne doit pas être vide")
        String lastName
) {

}

