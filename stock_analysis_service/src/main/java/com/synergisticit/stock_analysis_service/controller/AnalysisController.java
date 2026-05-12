package com.synergisticit.stock_analysis_service.controller;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.synergisticit.stock_analysis_service.service.AnalysisService;

@RestController
@RequestMapping("analysis")
public class AnalysisController {

	@Autowired
	AnalysisService analysisService;

	@GetMapping("/average/{symbol}")
	public ResponseEntity<BigDecimal> getAverage(@PathVariable String symbol) {
		return ResponseEntity.ok(analysisService.calculateAverage(symbol));

	}

	@GetMapping("/dailyChange/{symbol}")
	public ResponseEntity<BigDecimal> getDailyChange(@PathVariable String symbol) {
		return ResponseEntity.ok(analysisService.calculateDailyChangePercent(symbol));

	}

}
