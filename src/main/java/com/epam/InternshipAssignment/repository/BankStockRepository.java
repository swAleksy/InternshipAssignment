package com.epam.InternshipAssignment.repository;

import com.epam.InternshipAssignment.model.BankAsset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BankStockRepository extends JpaRepository<BankAsset, String> {}
