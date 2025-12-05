package com.example.banking.infrastructure.driving.rest.dto;

import com.example.banking.domain.model.Stock;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Stock")
public record StockDTO(
    @Schema(description = "Id", example = "20Y25112T709B2U")
    String id,

    @Schema(description = "Symbol of the stock", example = "GOOG")
    @NotBlank(message = "Le symbol de l'action est obligatoire")
    String symbol,

    @Schema(description = "ISIN of the stock", example = "US02079K3059")
    @NotBlank(message = "Le 'ISIN' de l'action est obligatoire")
    String isin,

    @Schema(description = "Price of the stock", example = "135")
    @NotBlank(message = "Le prix de l'action est obligatoire")
    @Min(value = 0, message = "Price must be > 0")
    long price,

    @Schema(description = "Name of the stock", example = "Alphabet Inc.hh")
    @NotBlank(message = "Le nom de l'action est obligatoire")
    String name,

    @Schema(description = "Date of stock price recording", example = "2025-12-05T10:00:00")
    @NotBlank(message = "La date d'enregistrement est obligatoire")
    String updatedAt
) {
    public static StockDTO fromDomain(Stock stock) {
        return new StockDTO(
                stock.id().id().toString(),
                stock.symbol().value(),
                stock.isin().value(),
                stock.price().value(),
                stock.name().value(),
                stock.updatedAt().value().toString()
        );
    }
}
