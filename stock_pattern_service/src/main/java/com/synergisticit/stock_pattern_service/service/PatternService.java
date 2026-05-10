package com.synergisticit.stock_pattern_service.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.synergisticit.stock_pattern_service.model.StockPattern;
import com.synergisticit.stock_pattern_service.repository.StockPatternRepository;

@Service
public class PatternService {

	@Autowired
	StockPatternRepository stockPatternRepository;
	private final RestTemplate restTemplate = new RestTemplate();

	@Value("${analysis.service.url}")
	private String analysisUrl;
	
	@Scheduled(fixedRate=36_00_000) // 1 hour
	public void autoPatternDetection() {
		try {
			System.out.println("Running scheduled pattern detection...");
			analyzeStock("AMZN", "1D");
			analyzeStock("MSFT", "1D");
			analyzeStock("AAPL", "1D");
			analyzeStock("TSLA", "1D");	
		}catch(Exception e) {
			System.err.append("Schejuled patter detection failed: "+ e.getMessage());
		}
	}

	public List<StockPattern> getPatterns(String symbol) {
		try {
			return stockPatternRepository.findBySymbol(symbol.trim().toUpperCase());
		}catch(Exception e) {
			System.err.println("Could not fetch patterns for "+ symbol +": "+e.getMessage());
			return Collections.emptyList();
		}
	}

	public List<StockPattern> analyzeStock(@PathVariable String symbol, @PathVariable String timeFrame) {
		symbol = symbol.toUpperCase();
		BigDecimal avg = BigDecimal.ZERO;
		BigDecimal change = BigDecimal.ZERO;

		// fetching the average price from analysis service
		try {
			avg = restTemplate.getForObject(analysisUrl + "average/" + symbol, BigDecimal.class);

		} catch (HttpServerErrorException e) {
			System.err.print("Analysis services retunred " + "500 Internal Server Error for avg(" + symbol + ": "
					+ e.getMessage());
		} catch (RestClientException e) {
			System.err.print("Could not reach Analysis service for avg(" + symbol + "): " + e.getMessage());
		}

		// fetching daily percent change
		try {
			change = restTemplate.getForObject(analysisUrl + "changePercent/" + symbol, BigDecimal.class);

		} catch (HttpServerErrorException e) {
			System.err.print("Analysis services retunred " + "500 Internal Server Error for change(" + symbol + ": "
					+ e.getMessage());
		} catch (RestClientException e) {
			System.err.print("Could not reach Analysis service for change(" + symbol + "): " + e.getMessage());
		}

		// safe values
		if (avg == null)
			avg = BigDecimal.ZERO;
		if (change == null)
			change = BigDecimal.ZERO;

		// detecting simple pattern
		String patternType;
		if (change.compareTo(BigDecimal.valueOf(2)) > 0) {
			patternType = "Uptrend";
		} else if (change.compareTo(BigDecimal.valueOf(-2)) < 0) {
			patternType = "Downtrend";
		} else {
			patternType = "Sideways";
		}

		// saving the detected pattern
		
			StockPattern pattern = new StockPattern();
			pattern.setSymbol(symbol);
			pattern.setPatternType(patternType);
			pattern.setTimeFrame(timeFrame);
			pattern.setDetecedAt(LocalDateTime.now());

			stockPatternRepository.save(pattern);
			System.out.println("Saved pattern for " + symbol + "=>" + patternType);
			return List.of(pattern);
		}
		//	System.err.println("Failed to save pattern for " + symbol + ": " + e.getMessage());
		
}
