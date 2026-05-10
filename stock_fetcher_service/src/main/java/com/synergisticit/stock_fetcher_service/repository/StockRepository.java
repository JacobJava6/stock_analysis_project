package com.synergisticit.stock_fetcher_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.synergisticit.stock_fetcher_service.model.StockData;

public interface StockRepository extends JpaRepository<StockData, Long> {

}
