package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.StudentDTO;
import com.example.repository.StudentRepository;
import com.example.services.StudentServices;

@RestController
@RequestMapping("/api/students")
public class StudentController {

	@Autowired
	private StudentServices studentServices;
	
	@Autowired
	private StudentRepository studentRepository;
	
	@RequestMapping("/email/{email}")
	public ResponseEntity<StudentDTO>getStudentByEmail(@PathVariable String email){
		return ResponseEntity.ok(studentServices.getStudentByEmail(email));
		
	}
	@RequestMapping("/id/{id}")
	public ResponseEntity<StudentDTO>getStudentById(@PathVariable Long id){
		return ResponseEntity.ok(studentServices.getStudentById(id));
		
	}
	@PostMapping
	public ResponseEntity<StudentDTO>createOrUpdateStudent(@RequestBody StudentDTO dto){
		return ResponseEntity.ok(studentServices.createOrUpdateStudent(dto));
	}
	
	@GetMapping("internal/conut")
	public ResponseEntity<Long>conutStudents(){
		return ResponseEntity.ok(studentRepository.count());
	}
	
}
