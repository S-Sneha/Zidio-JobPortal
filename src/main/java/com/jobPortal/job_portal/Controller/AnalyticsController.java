package com.jobPortal.job_portal.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobPortal.job_portal.DTO.AnalyticsResponse;
import com.jobPortal.job_portal.Service.AnalyticsService;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

	@Autowired
	private AnalyticsService analyticsService;
	
	@GetMapping("/summary")
	public ResponseEntity<AnalyticsResponse> getSummary(){
		return ResponseEntity.ok(analyticsService.collectData());
	}
}
