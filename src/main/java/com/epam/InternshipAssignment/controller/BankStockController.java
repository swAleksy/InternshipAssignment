package com.epam.InternshipAssignment.controller;

import com.epam.InternshipAssignment.dto.StocksDto;
import com.epam.InternshipAssignment.service.BankStockService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/stocks")
public class BankStockController {

    private final BankStockService bankStockService;

    public BankStockController(BankStockService bankStockService) {
        this.bankStockService = bankStockService;
    }

    @GetMapping
    public ResponseEntity<StocksDto> getStocks() {
        return ResponseEntity.ok(bankStockService.getStocks());
    }

    @PostMapping
    public ResponseEntity<Void> setStocks(@RequestBody StocksDto request) {
        bankStockService.setStocks(request);
        return ResponseEntity.ok().build();
    }
}