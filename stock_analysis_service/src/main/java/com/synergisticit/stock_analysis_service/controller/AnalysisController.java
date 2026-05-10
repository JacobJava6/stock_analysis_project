package com.synergisticit.stock_analysis_service.controller;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import com.synergisticit.stock_analysis_service.service.AnalysisService;


@Controller
@RequestMapping("analysis")
public class AnalysisController {
	
	@Autowired AnalysisService analysisService;
	
	@GetMapping("/average/{symbol}")
	public BigDecimal getAverage(@PathVariable String symbol){
		return analysisService.calculateAverage(symbol);
		
	}
	
	@GetMapping("/average/{symbol}")
	public BigDecimal getDailyChange(@PathVariable String symbol){
		return analysisService.calculateDailyChangePercent(symbol);
		
	}
	
	

}
