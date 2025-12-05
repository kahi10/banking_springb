package com.example.banking.infrastructure.driving.rest;

import com.example.banking.domain.model.Stock;
import com.example.banking.domain.usecase.CreateStock;
import com.example.banking.domain.usecase.ListStocks;
import com.example.banking.infrastructure.driving.exceptions.GlobalExceptionHandler;
import com.example.banking.infrastructure.driving.rest.dto.CreateStockRequest;
import com.example.banking.infrastructure.driving.rest.dto.StockDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stocks/")
public class StockController {
    private static final Logger logger = LoggerFactory.getLogger(StockController.class);
    private final ListStocks listStocks;
    private final CreateStock createStock;

    public StockController(ListStocks listStocks, CreateStock createStock) {
        this.listStocks = listStocks;
        this.createStock = createStock;
    }

    @GetMapping
    @Operation(summary = "Liste of all records of a stock")
    @ApiResponse(responseCode = "200", description = "Liste of all records of a stock")
    public List<StockDTO> list() {
        logger.info("Appel GET /stocks");
        var stocks = listStocks.all();
        return stocks.stream().map(StockDTO::fromDomain).toList();
    }

    @GetMapping("{isin}")
    @Operation(summary = "Liste of all records of a stock by isin")
    @ApiResponse(responseCode = "200", description = "Liste of all records of a stock by isin")
    public List<StockDTO> list(@PathVariable String isin) {
        logger.info("Appel GET /stocks/{isin}");
        var stocks = listStocks.allByIsin(new Stock.Isin(isin));
        return stocks.stream().map(StockDTO::fromDomain).toList();
    }

    @PostMapping
    @Operation(summary = "Create an account for a client")
    @ApiResponse(responseCode = "201", description = "Stock created")
    @ApiResponse(
            responseCode = "400",
            description = "Invalid data",
            content = @Content(
                    schema = @Schema(implementation = GlobalExceptionHandler.class) // TODO: Specific exception handling
            )
    )
    @ApiResponse(
            responseCode = "500",
            description = "Technical error",
            content = @Content(
                    schema = @Schema(implementation = GlobalExceptionHandler.class) // TODO: Specific exception handling
            )
    )
    @ResponseStatus(HttpStatus.CREATED)
    public StockDTO create(@RequestBody @Valid CreateStockRequest request) {
        logger.info("Creating new stock");
        Stock stock = this.createStock.create(
                new Stock.Symbol(request.symbol()),
                new Stock.Isin(request.isin()),
                new Stock.Price(request.price()),
                new Stock.Name(request.name()),
                Stock.UpdatedAt.fromString(request.updatedAt())
        );
        return StockDTO.fromDomain(stock);
    }

}
