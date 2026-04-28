package com.epam.InternshipAssignment.controller;

import com.epam.InternshipAssignment.dto.OperationReqTypeDto;
import com.epam.InternshipAssignment.dto.StocksDto;
import com.epam.InternshipAssignment.service.WalletService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/wallets")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping("/{wallet_id}/stocks/{stock_name}")
    // Use ResponseEntity to control status codes (200, 400, 404)
    public ResponseEntity<Void> stockOperation(@PathVariable String wallet_id, @PathVariable String stock_name, @RequestBody OperationReqTypeDto request) { // Need a DTO for {type: "buy"}
        return walletService.stockOperation(wallet_id, stock_name, request.type());
    }

    @GetMapping("/{wallet_id}")
    public ResponseEntity<StocksDto> getWalletState(@PathVariable String wallet_id) {
        return walletService.getWalletById(wallet_id);
    }

    @GetMapping("/{wallet_id}/stocks/{stock_name}")
    public ResponseEntity<Integer> getStockQuantity(
            @PathVariable String wallet_id,
            @PathVariable String stock_name) {
        return walletService.getQuantity(wallet_id, stock_name);
    }
}
