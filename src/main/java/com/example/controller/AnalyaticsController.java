package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.AnalyaticResponse;
import com.example.services.AnalyaticsServices;

@RestController
@RequestMapping("/api/anlyatics")
public class AnalyaticsController {

	@Autowired
	private AnalyaticsServices analyaticsServices;
	
	@GetMapping("/summery")
	public ResponseEntity<AnalyaticResponse> getSummery(){
		return ResponseEntity.ok(analyaticsServices.collectData());
		
	}
	
}
