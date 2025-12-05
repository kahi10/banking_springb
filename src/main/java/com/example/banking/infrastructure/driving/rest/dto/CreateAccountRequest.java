package com.example.banking.infrastructure.driving.rest.dto;

import  io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Creation account request")
public record CreateAccountRequest(

        @Schema(description = "Name of the account", example = "Compte courant")
        @NotBlank(message = "Name is required")
        String name,

        @Schema(
                description = "Type of the account",
                allowableValues = {
                        "COMPTE_COURANT",
                        "LIVRET_A",
                        "LDD",
                        "PEA",
                        "CTO",
                        "PEL",
                },
                example = "COMPTE_COURANT")
        @NotNull(message = "t")
        String type,

        @Schema(description = "Amount in cents of the accounts", example = "100000")
        @Min(value = 0, message = "Amount cents must be > 0")
        long amountCents
) {

}