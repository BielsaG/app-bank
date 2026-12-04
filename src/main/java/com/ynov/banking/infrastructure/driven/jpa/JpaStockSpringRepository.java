package com.ynov.banking.infrastructure.driven.jpa;

import com.ynov.banking.infrastructure.driven.jpa.entity.StockEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaStockSpringRepository extends JpaRepository<StockEntity, String> {
}
