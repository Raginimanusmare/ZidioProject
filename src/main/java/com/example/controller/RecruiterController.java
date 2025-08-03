package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.RecruiterDTO;
import com.example.repository.RecruiterRepository;
import com.example.services.RecruiterServices;

@RestController
@RequestMapping("/api/recruiters")
public class RecruiterController {
	
	@Autowired
	private RecruiterServices recruiterServices;
	
	@Autowired
	private RecruiterRepository recruiterRepository;
	
	@PostMapping("/regsiter")
	public ResponseEntity<RecruiterDTO> register(@RequestBody RecruiterDTO dto) {
		return ResponseEntity.ok(recruiterServices.createRecruiter(dto));
	}
	
	@GetMapping("/{eamil}")
	public ResponseEntity<RecruiterDTO>getByEmail(@PathVariable String email){
		return ResponseEntity.ok(recruiterServices.getRecruiterByEmail(email));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<RecruiterDTO>getById(@PathVariable Long id){
		return ResponseEntity.ok(recruiterServices.getRecruiterById(id));
	}

	public ResponseEntity<Long>conutRecruiters(){
		return ResponseEntity.ok(recruiterRepository.count());
	}
	
}
