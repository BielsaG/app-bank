package com.ynov.banking.domain.usecase.stock;

import com.ynov.banking.domain.model.Stock;
import com.ynov.banking.domain.port.StockRepository;

import java.util.List;

public class ListStocks {
    private final StockRepository stockRepository;

    public ListStocks(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    public List<Stock> findAll() {
        return stockRepository.findAll();
    }
}
