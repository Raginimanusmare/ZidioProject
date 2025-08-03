package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.EmailRequest;
import com.example.services.EmailServies;

@RestController
@RequestMapping("/api/notifify")
public class EmailController {

	@Autowired
	private EmailServies emailServies;
	
	@PostMapping("/send")
	public ResponseEntity<String>send(@RequestBody EmailRequest request){
		return ResponseEntity.ok(emailServies.sendEmail(request));
		
		
		
		
	}
	
}
