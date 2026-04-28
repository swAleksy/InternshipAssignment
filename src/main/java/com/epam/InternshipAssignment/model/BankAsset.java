package com.epam.InternshipAssignment.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class BankAsset {
    @Id
    private String stockName;
    private Integer quantity;
}
