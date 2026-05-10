package com.synergisticit.stock_fetcher_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.synergisticit.stock_fetcher_service.model.StockData;
import com.synergisticit.stock_fetcher_service.service.StockService;

@RestController
@RequestMapping("/stocks")
public class StockController {
	@Autowired StockService stockService;
	
	@GetMapping("/fetch/{symbol}")
	public StockData fetchStock(@PathVariable String symbol) {
		return stockService.fetchStock(symbol);
	}
	
	
	
}
