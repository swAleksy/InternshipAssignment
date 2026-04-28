package com.epam.InternshipAssignment.service;

import com.epam.InternshipAssignment.dto.StockDto;
import com.epam.InternshipAssignment.dto.StocksDto;
import com.epam.InternshipAssignment.model.BankAsset;
import com.epam.InternshipAssignment.repository.BankStockRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class BankStockService {
    private final BankStockRepository bankStockRepository;

    public BankStockService(BankStockRepository bankStockRepository){
        this.bankStockRepository = bankStockRepository;
    }

    public StocksDto getStocks() {
        List<StockDto> stocks = bankStockRepository.findAll().stream()
                .map(s -> new StockDto(s.getStockName(), s.getQuantity()))
                .toList();

        return new StocksDto(stocks);
    }

    @Transactional
    public void setStocks(StocksDto req) {
        bankStockRepository.deleteAll();
        List<BankAsset> assets = req.stocks().stream()
                .map(stockDto -> {
                    BankAsset asset = new BankAsset();
                    asset.setStockName(stockDto.name());
                    asset.setQuantity(stockDto.quantity());
                    return asset;
                }).toList();
        bankStockRepository.saveAll(assets);
    }

    public boolean stockExistisInBank(String stockName) {
        return bankStockRepository.existsById(stockName);
    }

    public boolean bankHasStock(String stockName) {
        Optional<BankAsset> asset = bankStockRepository.findById(stockName);
        if (asset.isPresent())
            return asset.get().getQuantity() > 0;
        return false;
    }

    public void decrementBankStock(String stockName){
        BankAsset asset = bankStockRepository.findById(stockName).orElseThrow();
        asset.setQuantity(asset.getQuantity() - 1);
        bankStockRepository.save(asset);
    }

    public void incrementBankStock(String stockName) {
        BankAsset asset = bankStockRepository.findById(stockName).orElseThrow();
        asset.setQuantity(asset.getQuantity() + 1);
        bankStockRepository.save(asset);
    }
}
