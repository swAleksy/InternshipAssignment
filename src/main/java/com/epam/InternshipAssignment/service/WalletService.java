package com.epam.InternshipAssignment.service;

import com.epam.InternshipAssignment.dto.StockDto;
import com.epam.InternshipAssignment.dto.StocksDto;
import com.epam.InternshipAssignment.model.AuditLog;
import com.epam.InternshipAssignment.model.Stock;
import com.epam.InternshipAssignment.model.Wallet;
import com.epam.InternshipAssignment.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class WalletService {
    private final WalletRepository walletRepository;
    private final StockRepository stockRepository;
    private final AuditLogRepository auditLogRepository;
    private final BankStockService bankStockService;

    public WalletService(WalletRepository walletRepository,
                        StockRepository stockRepository,
                        AuditLogRepository auditLogRepository,
                        BankStockService bankStockService) {

        this.walletRepository = walletRepository;
        this.stockRepository = stockRepository;
        this.auditLogRepository = auditLogRepository;
        this.bankStockService = bankStockService;
    }

    @Transactional
    public ResponseEntity<Void> stockOperation(String walletId, String stockName, String type){
        if (!bankStockService.stockExistisInBank(stockName))
            return ResponseEntity.notFound().build();

        if (!walletRepository.existsById(walletId)) {
            Wallet wallet = new Wallet();
            wallet.setId(walletId);
            walletRepository.save(wallet);
        }

        if ("buy".equalsIgnoreCase(type)){
            if(!bankStockService.bankHasStock(stockName)){
                return ResponseEntity.badRequest().build();
            }
            bankStockService.decrementBankStock(stockName);

            Stock stock = stockRepository.findByWalletIdAndStockName(walletId, stockName)
                    .orElseGet(() -> {
                        Stock s = new Stock();
                        s.setWalletId(walletId);
                        s.setStockName(stockName);
                        s.setQuantity(0);
                        return s;
                    });
            stock.setQuantity(stock.getQuantity() + 1);
            stockRepository.save(stock);

        } else if ("sell".equalsIgnoreCase(type)) {
            Stock stock = stockRepository.findByWalletIdAndStockName(walletId, stockName)
                    .filter(s -> s.getQuantity() > 0)
                    .orElse(null);

            if (stock == null)
                return ResponseEntity.badRequest().build();

            stock.setQuantity(stock.getQuantity() - 1);
            stockRepository.save(stock);
            bankStockService.incrementBankStock(stockName);
        } else {
            return ResponseEntity.badRequest().build();
        }

        AuditLog log = new AuditLog();
        log.setType(type.toLowerCase());
        log.setWalletId(walletId);
        log.setStockName(stockName);
        auditLogRepository.save(log);

        return ResponseEntity.ok().build();
    }

    public ResponseEntity<StocksDto> getWalletById(String walletId){
        if (!walletRepository.existsById(walletId))
            return ResponseEntity.notFound().build();

        List<StockDto> stocks = stockRepository.findByWalletId(walletId).stream()
                .map(s -> new StockDto(s.getStockName(), s.getQuantity()))
                .toList();

        return ResponseEntity.ok(new StocksDto(walletId, stocks));
    }

    public ResponseEntity<Integer> getQuantity(String walletId, String stockName) {
        if (!walletRepository.existsById(walletId))
            return ResponseEntity.notFound().build();

        int quantity = stockRepository.findByWalletIdAndStockName(walletId, stockName)
                .map(Stock::getQuantity)
                .orElse(0);

        return ResponseEntity.ok(quantity);
    }
}
