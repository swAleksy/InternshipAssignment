package com.epam.InternshipAssignment.dto;

import java.util.List;

public record StocksDto(String id, List<StockDto> stocks) {
    public StocksDto(List<StockDto> stocks) { this(null, stocks); }
}