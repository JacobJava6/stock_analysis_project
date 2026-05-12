package com.synergisticit.stock_analysis_service.service;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.synergisticit.stock_analysis_service.model.StockData;

@Service
public class AnalysisService {

	@Value("${fetcher.service.url}")
	private String fetcherUrl;

	private final RestTemplate restTemplate = new RestTemplate();

	public BigDecimal calculateAverage(String symbol) {
		symbol = symbol.trim().toUpperCase();
		try {
			StockData data = restTemplate.getForObject(fetcherUrl + symbol, StockData.class);
			if (data == null || data.getPrice() == null) {
				System.err.println("Null response for " + symbol + " from fetcher service.");
				return BigDecimal.ZERO;
			}
			return data.getPrice();
		} catch (HttpClientErrorException | HttpServerErrorException e) {
			System.err.println("Fetcher Service returned error for symbol " + symbol + ": " + e.getMessage());
			return BigDecimal.ZERO;
		} catch (RestClientException e) {
			System.err.println("Network error while contacting fetcher service for " + symbol + ": " + e.getMessage());
			return BigDecimal.ZERO;
		} catch (Exception e) {
			System.err.println(
					"Unexpected error while contacting calculating the averagefor " + symbol + ": " + e.getMessage());
			return BigDecimal.ZERO;
		}
	} // end of calculateAverage

	public BigDecimal calculateDailyChangePercent(String symbol) {
		symbol = symbol.toUpperCase();
		try {
			StockData data = restTemplate.getForObject(fetcherUrl + symbol, StockData.class);

			if (data == null || data.getPrice() == null || data.getChange() == null) {
				System.err.print("Incomplete data for " + symbol);
				return BigDecimal.ZERO;
			}

			if (data.getPrice().compareTo(BigDecimal.ZERO) == 0)
				return BigDecimal.ZERO;

			return data.getChange().divide(data.getPrice(), 4, BigDecimal.ROUND_HALF_UP)
					.multiply(BigDecimal.valueOf(100));
		} catch (HttpClientErrorException | HttpServerErrorException e) {
			System.err.println("Fetcher API returned error for " + symbol + ": " + e.getMessage());
			return BigDecimal.ZERO;
		} catch (RestClientException e) {
			System.err.println("Network error while contacting the Fetcherfor " + symbol + ": " + e.getMessage());
			return BigDecimal.ZERO;
		} catch (Exception e) {
			System.err.println(
					"Unexpected error while calculating daily change percent for " + symbol + ": " + e.getMessage());
			return BigDecimal.ZERO;
		}

	}
}
