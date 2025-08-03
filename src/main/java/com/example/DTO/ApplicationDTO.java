package com.example.DTO;



import java.util.Date;

import com.example.Enum.Status;

//import ch.qos.logback.core.status.Status;

public class ApplicationDTO {

	public Long id;
	public Long studentId;
	public String resumeUrl;
	public Long jobId;
	public Status status;
	
	public Date appliedDate;
	
	public ApplicationDTO() {}

	
	public ApplicationDTO(Long id, Long studentId, String resumeUrl, Long jobId, Status status, Date appliedDate) {
		
		this.id = id;
		this.studentId = studentId;
		this.resumeUrl = resumeUrl;
		this.jobId = jobId;
		this.status = status;
		this.appliedDate = appliedDate;
		
		
	}
  
	


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public Long getStudentId() {
		return studentId;
	}


	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}


	public String getResumeUrl() {
		return resumeUrl;
	}


	public void setResumeUrl(String resumeUrl) {
		this.resumeUrl = resumeUrl;
	}


	public Long getJobId() {
		return jobId;
	}


	public void setJobId(Long jobId) {
		this.jobId = jobId;
	}


	public Status getStatus() {
		return status;
	}


	public void setStatus(Status status) {
		this.status = status;
	}


	public Date getAppliedDate() {
		return appliedDate;
	}


	public void setAppliedDate(Date appliedDate) {
		this.appliedDate = appliedDate;
	}

	
}
