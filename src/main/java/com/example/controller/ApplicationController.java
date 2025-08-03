package com.example.controller;

//import java.util.List;


//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;

//import com.example.DTO.ApplicationDTO;
//import com.example.repository.ApplicationRepository;
//import com.example.services.ApplicationService;
//import com.example.Enum.Status;
//import com.example.entity.Application;

//@CrossOrigin
//@RestController
//@RequestMapping("/api/applications")
//public class ApplicationController {

	//@Autowired
	//private ApplicationService applicationService; 
	
	
	
	// @PostMapping("/apply")
	  //  public ResponseEntity<ApplicationDTO> apply(@RequestBody ApplicationDTO dto) {
	    //    return ResponseEntity.ok(applicationService.apply(dto)); 
	    //}
	 //@GetMapping("/student/{studentId}")
	   // public ResponseEntity<List<ApplicationDTO>> getApplicationByStudentId(@PathVariable Long studentId) {
	     //   return ResponseEntity.ok(applicationService.getApplicationByStudentId(studentId));
	    //}
	 //@GetMapping("/job/{jobId}")
	   // public ResponseEntity<List<ApplicationDTO>> getApplicationByJobId(@PathVariable Long jobId) {
	     //   return ResponseEntity.ok(applicationService.getApplicationByJobId(jobId));
	    //}	
	 //@PostMapping("/{id}/status")
	   // public ResponseEntity<Void> updateStatus(@PathVariable Long id, @RequestParam Status status) {
		 //return ResponseEntity.ok().build() applicationService.updateStatus(id, status); 
	       
	    //}
	
	
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.example.service.ApplicationService;
//import com.example.DTO.ApplicationDTO;
//import com.example.DTO.UpdateApplicationStatusDTO;
//
//
//@RestController
//@RequestMapping("/ap/applications")
//public class ApplicationController {
//
//
//    @Autowired
//    private ApplicationService applicationService;
//
//
//    @PostMapping("/apply")
//    public ResponseEntity<String>apply(@RequestBody ApplicationDTO dto ){
//        applicationService.applyJob(dto);
//        return ResponseEntity.ok("Application Submitted");
//
//    }
//
//    @GetMapping("/job/{employeeEmail}")
//    public ResponseEntity<List<ApplicationDTO>>getByEmployeeEmail(@PathVariable String employeeEmail){
//        return ResponseEntity.ok(applicationService.getByEmployeeEmail(employeeEmail));
//    }
//    @GetMapping("/job/{recruiterEmail}")
//    public ResponseEntity<List<ApplicationDTO>>getByRecruiterEmail(@PathVariable String recruiterEmail){
//        return ResponseEntity.ok(applicationService.getByRecruiterEmail(recruiterEmail));
//    }
//
//    @GetMapping("/job{jobId}")
//    public ResponseEntity<List<ApplicationDTO>>getByJobId(@PathVariable Long jobId){
//        return ResponseEntity.ok(applicationService.getByJobId(jobId));
//    }
//    @PutMapping("/status")
//    public ResponseEntity<String>updateApplicationStatus(@RequestBody UpdateApplicationStatusDTO dto){
//        applicationService.updateApplicationStatus(dto);
//        return ResponseEntity.ok("Status Update ");
//    }
//	
//	
//	
//	

//	
//}


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import com.example.services.ApplicationService;
import com.example.DTO.ApplicationDTO;
import com.example.DTO.UpdateApplicationStatusDTO;


@RestController
@RequestMapping("/ap/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @PostMapping("/apply")
    public ResponseEntity<String> apply(@RequestBody ApplicationDTO dto) {
        applicationService.apply(dto);
        return ResponseEntity.ok("Application Submitted");
    }

    @GetMapping("/employee/{employeeEmail}")
    public ResponseEntity<List<ApplicationDTO>> getByEmployeeEmail(@PathVariable String employeeEmail) {
        return ResponseEntity.ok(applicationService.getByEmployeeEmail(employeeEmail));
    }

    @GetMapping("/recruiter/{recruiterEmail}")
    public ResponseEntity<List<ApplicationDTO>> getByRecruiterEmail(@PathVariable String recruiterEmail) {
        return ResponseEntity.ok(applicationService.getByRecruiterEmail(recruiterEmail));
    }

    @GetMapping("/job/{jobId}")
    public ResponseEntity<List<ApplicationDTO>> getByJobId(@PathVariable Long jobId) {
        //return ResponseEntity.ok(applicationService.getByJobId(jobId));
    	return ResponseEntity.ok(applicationService.getApplicationByJobId(jobId));

    }

//    @PutMapping("/status")
//    public ResponseEntity<String> updateApplicationStatus(@RequestBody UpdateApplicationStatusDTO dto) {
//        applicationService.updateStatus(dto.getId(), dto.getStatus());
//        return ResponseEntity.ok("Status Updated");
////    }
//    @PutMapping("/status")
//    public ResponseEntity<String> updateApplicationStatus(@RequestBody UpdateApplicationStatusDTO dto) {
//        applicationService.updateStatus(dto.getId(), dto.getStatus());
//        return ResponseEntity.ok("Status Updated");
//    }
    @PutMapping("/status")
    public ResponseEntity<String> updateApplicationStatus(@RequestBody UpdateApplicationStatusDTO dto) {
        applicationService.updateStatus(dto.getId(), dto.getStatus());
        return ResponseEntity.ok("Status Updated");
    }


}

