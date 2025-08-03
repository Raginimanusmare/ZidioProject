package com.example.entity;



import java.util.Date;
import com.example.Enum.Status;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="applications")
public class Application {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Long studentId;
	private String resumeUrl;
	private Long jobId;
	private Status status;
	private String employeeEmail;
	private Date appliedDate;
	
	
	public Application() {}
	public Application(Long id, Long studentId, String resumeUrl, Long jobId, Status status,String employeeEmail, Date appliedDate) {
		super();
		this.id = id;
		this.studentId = studentId;
		this.resumeUrl = resumeUrl;
		this.jobId = jobId;
		this.status = status;
		this.appliedDate = appliedDate;
		this.employeeEmail=employeeEmail;
		
	}

	public String getEmployeeEmail() {
		return employeeEmail;
	}
	public void setEmployeeEmail(String employeeEmail) {
		this.employeeEmail = employeeEmail;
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
