package com.synergisticit.stock_pattern_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.synergisticit.stock_pattern_service.model.StockPattern;
import com.synergisticit.stock_pattern_service.service.PatternService;

@RestController
@RequestMapping("/patterns")
public class PatternController {

	@Autowired
	PatternService patternService;

	@GetMapping("/{symbol}")
	ResponseEntity<List<StockPattern>> getPatterns(@PathVariable String symbol) {
		return ResponseEntity.ok(patternService.getPatterns(symbol));
	}

	@GetMapping("/{symbol}/{timeFrame}")
	ResponseEntity<List<StockPattern>> anayzeStock(@PathVariable String symbol, @PathVariable String timeFrame) {

		return ResponseEntity.ok(patternService.analyzeStock(symbol, timeFrame));
	}
}
