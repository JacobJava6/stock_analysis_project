package com.synergisticit.stock_api_gateway.controller;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/stock")
public class StockFlowController {
	private final RestTemplate restTemplate = new RestTemplate();

	@Value("${fetcher.url}")
	private String fetcherUrl;
	
	@Value("${analysis.url}")
	private String analysisUrl;
	
	
	@Value("${pattern.url}")
	private String patternUrl;

	@PostMapping("/full-analysis/{symbol}")
	public ResponseEntity<Map<String, Object>> fullStockAnalysis(@PathVariable String symbol) {

		Map<String, Object> result = new HashMap<>();
		Map<String, Object> stockData = null;
		BigDecimal avg = BigDecimal.ZERO;
		BigDecimal change = BigDecimal.ZERO;
		Map[] pattern = new Map[0];
		try {
			try {
				stockData = restTemplate.postForObject(fetcherUrl + "stocks/fetch" + symbol, null, Map.class);
				result.put("stockData", stockData);
			} catch (Exception e) {
				result.put("stockDataError", "Fetcher Service Failed: " + e.getMessage());
			}
			
			//====================Analysis Service================
			try {
				avg = restTemplate.getForObject(analysisUrl +"/analysis/average/"+symbol, BigDecimal.class);
				change = restTemplate.getForObject(analysisUrl +"/analysis/changePercent/"+symbol, BigDecimal.class);
				Map<String, Object> analysisResult = new HashMap<>();
				analysisResult.put("averagePrice", avg);
				analysisResult.put("dailyChangePercent", change);
				
				result.put("analysis", analysisResult);
			}catch(Exception e) {
				result.put("analysisError", "Analysis Service Failed: " + e.getMessage());
			}
			
			//====================Pattern Service================
			try {
				pattern = restTemplate.postForObject(patternUrl, "patterns/analyze"+symbol, null, Map[].class);
				result.put("pattern", pattern);
			}catch(Exception e) {
				result.put("patternError", "Pattern Service Failed: " + e.getMessage());
			}

			result.put("status", "SUCCESS");
			return ResponseEntity.ok(result);
		} catch (Exception e) {
			result.put("status", "FAILED");
			result.put("error", e.getMessage());
			return ResponseEntity.internalServerError().body(result);
		}

	}

}
