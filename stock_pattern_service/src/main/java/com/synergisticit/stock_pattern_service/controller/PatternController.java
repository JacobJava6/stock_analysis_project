package com.synergisticit.stock_pattern_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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
	List<StockPattern> getPatterns(@PathVariable String symbol) {
		return patternService.getPatterns(symbol);
	}

	@GetMapping("/{symbol}/{timeFrame}")
	List<StockPattern> anayzeStock(@PathVariable String symbol, @PathVariable String timeFrame) {

		return patternService.analyzeStock(symbol, timeFrame);
	}
}
