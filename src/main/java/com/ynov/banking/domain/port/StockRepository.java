package com.ynov.banking.domain.port;

import com.ynov.banking.domain.model.Stock;

import java.util.List;

public interface StockRepository {

    List<Stock> findAll();

}
