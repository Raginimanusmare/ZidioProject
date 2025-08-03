package com.example.services;

//import java.util.List;
//import java.util.stream.Collectors;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.example.DTO.ApplicationDTO;
//import com.example.Enum.Status;
//import com.example.entity.Application;
//import com.example.repository.ApplicationRepository;
//
//@Service
//public class ApplicationService {
//
//	@Autowired
//	private ApplicationRepository applicationRepository;
//	
//	public ApplicationDTO apply(ApplicationDTO dto) {
//		Application app= new Application();
//		app.setId(dto.id);
//		app.setStudentId(dto.studentId);
//		app.setJobId(dto.jobId);
//		app.setResumeUrl(dto.resumeUrl);
//		app.setStatus(dto.status);
//		app.setAppliedDate(dto.appliedDate);
//		
//		Application saved = applicationRepository.save(app);
//		
//		return new ApplicationDTO(saved.getId(),saved.getStudentId(),saved.getJobId(),saved.getResumeUrl(),saved.getStatus(),saved.getAppliedDate());
//	}
//
//	public List<ApplicationDTO>getApplicationByStudentId(Long studentId){
//		return applicationRepository.findByStudentId(studentId)
//				.stream().map(app-> new ApplicationDTO(app.getId(),app.getStudentId(),app.getJobId(),app.getResumeUrl(),app.getStatus(),app.getAppliedDate()))
//		        .collect(Collectors.toList());
//	}
//	public List<ApplicationDTO>getApplicationByJobId(Long jobId){
//		return applicationRepository.findByJobId(jobId)
//		.stream().map(app-> new ApplicationDTO(app.getId(),app.getStudentId(),app.getJobId(),app.getResumeUrl(),app.getStatus(),app.getAppliedDate()))
//        .collect(Collectors.toList());
//	}
//	
//    public void updateStatus(Long id ,Status status) {
//		Application app = applicationRepository.findById(id).orElseThrow(()-> new RuntimeException("pplication not found"));
//		app.setStatus(status);
//		applicationRepository.save(app);
//		
//	}
//}
//


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.DTO.ApplicationDTO;
import com.example.Enum.Status;
import com.example.entity.Application;
import com.example.repository.ApplicationRepository;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    private ApplicationDTO mapToDTO(Application app) {
        return new ApplicationDTO(
            app.getId(),
            app.getStudentId(),
            app.getResumeUrl(),
            app.getJobId(),
            app.getStatus(),
            app.getAppliedDate()
        );
    }

    public ApplicationDTO apply(ApplicationDTO dto) {
        Application app = new Application();
        app.setId(dto.id);
        app.setStudentId(dto.studentId);
        app.setJobId(dto.jobId);
        app.setResumeUrl(dto.resumeUrl);
        app.setStatus(dto.status);
        app.setAppliedDate(dto.appliedDate);

        return mapToDTO(applicationRepository.save(app));
    }

    public List<ApplicationDTO> getApplicationByStudentId(Long studentId) {
        return applicationRepository.findByStudentId(studentId)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }

    public List<ApplicationDTO> getApplicationByJobId(Long jobId) {
        return applicationRepository.findByJobId(jobId)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }

    public void updateStatus(Long id, Status status) {
        Application app = applicationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Application not found"));
        app.setStatus(status);
        applicationRepository.save(app);
    }
    public List<ApplicationDTO> getByEmployeeEmail(String employeeEmail) {
        return applicationRepository.findByEmployeeEmail(employeeEmail)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }

    public List<ApplicationDTO> getByRecruiterEmail(String recruiterEmail) {
        return applicationRepository.findByRecruiterEmail(recruiterEmail)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }

   

    


	
}


