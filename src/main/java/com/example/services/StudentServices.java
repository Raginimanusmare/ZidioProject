package com.example.services;

import org.springframework.beans.factory.annotation.Autowired;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.DTO.StudentDTO;
import com.example.entity.Student;
import com.example.repository.StudentRepository;

@Service
public class StudentServices {

	@Autowired
	private StudentRepository studentRepository;
	
	 public StudentDTO createOrUpdateStudent(StudentDTO dto) {
	        Student student = new Student(
	        	dto.id, 
	            dto.name,
	            dto.email,
	            dto.phone,
	            dto.qualification,
	            dto.resumeleURL);
	        
	        
	       // Student student2 = new Student(dto.id,dto.name,dto.email,dto.phone,dto.qualification,dto.resumeleURL);
		     //return dto;
		     
	        Student saved = studentRepository.save(student);
	        return mapToDTO(saved);

		     
			
		}
		public StudentDTO getStudentByEmail(String email) {
			Student student = studentRepository.findByEmail(email).orElseThrow(()->  new RuntimeException("Student not found with email: " + email));
					return mapToDTO(student);
			
		}
		
		public StudentDTO getStudentById(Long id) {
			Student student = studentRepository.findById(id).orElseThrow(()-> new RuntimeException("Student not found with id: " + id));
					return mapToDTO(student);
		}
		
		private StudentDTO mapToDTO(Student student) {
			return new StudentDTO(
					student.getId(),
					student.getName(),
					student.getEmail(),
					student.getPhone(),
					student.getQualifiaction(),
					student.getResumeURL());
					
					
		}
		
		
		
		
		
		
		
		
		
		
		
}
