package com.ynov.banking.infrastructure.driven.jpa;

import com.github.f4b6a3.ulid.Ulid;
import com.ynov.banking.domain.model.Stock;
import com.ynov.banking.domain.port.StockRepository;
import com.ynov.banking.infrastructure.driven.jpa.entity.StockEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JpaStockRepository implements StockRepository {

    private final JpaStockSpringRepository jpaStockSpringRepository;

    public JpaStockRepository(JpaStockSpringRepository jpaStockSpringRepository) {
        this.jpaStockSpringRepository = jpaStockSpringRepository;
    }

    @Override
    public List<Stock> findAll() {
        return jpaStockSpringRepository.findAll().stream()
                .map(JpaStockRepository::toDomain)
                .toList();
    }

    private static Stock toDomain(StockEntity entity) {
        return new Stock(
                Ulid.from(entity.getId()),
                entity.getSymbol(),
                entity.getName(),
                entity.getPrice(),
                entity.getCurrency(),
                entity.getVariation()
        );
    }
}
