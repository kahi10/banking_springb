package com.example.banking.infrastructure.driving.rest.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import com.example.banking.domain.model.Account;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "A bank account")
public record AccountDTO(
        @Schema(description = "Id", example = "20Y25112T709B2U")
        String id,

        @Schema(description = "Name of the account", example = "Compte courant")
        @NotBlank(message = "Le nom du compte est obligatoire")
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
        String type,

        @Schema(description = "Amount in cents of the accounts", example = "100000")
        @Min(value = 0, message = "Amount cents must be > 0")
        long amountCents
) {
    public static AccountDTO fromDomain(Account account) {
        return new AccountDTO(
                account.id().id().toString(),
                account.name().value(),
                account.type().toString(),
                account.amount().value()
        );
    }
}