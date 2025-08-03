package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.JobPostDTO;
import com.example.Enum.JobType;
import com.example.repository.JobPostRepository;
import com.example.services.JobPostServices;

@RestController
@RequestMapping("/api/jobPosts")
public class JobPostController {

    @Autowired
    private JobPostServices jobPostServices;
     
    @Autowired
    private JobPostRepository jobPostRepository;
    @PostMapping
    public ResponseEntity<JobPostDTO> createJob(@RequestBody JobPostDTO dto) {
        return ResponseEntity.ok(jobPostServices.postJob(dto));
    }

    @GetMapping("/postedEmail")
    public ResponseEntity<List<JobPostDTO>> getByPostedEmail(@RequestParam String email) {
        return ResponseEntity.ok(jobPostServices.getByPostedEmail(email));
    }

    @GetMapping("/jobTitle")
    public ResponseEntity<List<JobPostDTO>> getByJobTitle(@RequestParam String jobTitle) {
        return ResponseEntity.ok(jobPostServices.getByJobTitle(jobTitle));
    }

    @GetMapping("/jobType")
    public ResponseEntity<List<JobPostDTO>> getByJobType(@RequestParam String jobType) {
        return ResponseEntity.ok(jobPostServices.getByJobType(JobType.valueOf(jobType)));
    }

    @GetMapping("/companyName")
    public ResponseEntity<List<JobPostDTO>> getByCompanyName(@RequestParam String companyName) {
        return ResponseEntity.ok(jobPostServices.getByCompanyName(companyName));
    }
    
    @GetMapping("/internal/conut")
    public ResponseEntity<Long>countJobPosts(){
    	return ResponseEntity.ok(jobPostRepository.count());
    }
    
    
    
    
}
