package com.epam.InternshipAssignment.repository;

import com.epam.InternshipAssignment.model.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StockRepository extends JpaRepository<Stock, Long> {

    List<Stock> findByWalletId(String walletId);
    Optional<Stock> findByWalletIdAndStockName(String walletId, String stockName);
}
