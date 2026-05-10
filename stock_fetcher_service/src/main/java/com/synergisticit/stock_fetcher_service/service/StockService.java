package com.synergisticit.stock_fetcher_service.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.client.RestTemplate;

import com.synergisticit.stock_fetcher_service.model.StockData;
import com.synergisticit.stock_fetcher_service.repository.StockRepository;

@Service
public class StockService {
	@Autowired StockRepository stockRepository;
	RestTemplate restTemplate = new RestTemplate();
	ConcurrentHashMap<String, StockData> chm = new ConcurrentHashMap<>();
	
	
	@Value("${finnhub.api.key}")
	private String apiKey;
	
	
	public StockData fetchStock(String symbol) {
		String url =String.format("https://finnhub.io/api/v1/quote?symbol=%s&token=%s"
				, symbol.toUpperCase()
				,apiKey
				);
		
		
		Map<String, Object> response = restTemplate.getForObject(url, Map.class);
		BigDecimal current = parseBigDecimal(response.get("c"));
		
		BigDecimal change = parseBigDecimal(response.get("c"));
		StockData stockData = new StockData();
		stockData.setSymbol(symbol.toUpperCase());
		
		stockData.setPrice(current);
		stockData.setChange(change);
		stockData.setFetchedDate(LocalDateTime.now());
		return stockData;
	}
	
	private BigDecimal parseBigDecimal(Object value ) {
		try {
		if(value==null) return BigDecimal.ZERO;
		  return new BigDecimal(value.toString());
		} catch(Exception e) {
			return BigDecimal.ZERO;
		}
	
	}

}
