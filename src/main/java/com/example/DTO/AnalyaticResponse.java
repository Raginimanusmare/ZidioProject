package com.example.DTO;

public class AnalyaticResponse {
        public Long totalAuth;
	    public Long totalStudents;
	    public Long totalRecuriters;
	    public Long totalJobPosts;
	    public Long totalApplications;
	    public Long totalAdmins;
	    public Long totalEmails;
	    public Long totalFileUpload;
        public Long totalSubscriptionPlan;
        public Long totalPayment;
        public Long totalPaymentUserStatus;
        
	    
	    public AnalyaticResponse() {}

	    public AnalyaticResponse(Long totalAuth,
	    		                 Long totalStudents, 
	    		                 Long totalRecuriters,
	    		                 Long totalJobPosts,
	    		                 Long totalApplications,
	                             Long totalAdmins, 
	                             Long totalEmails, 
	                             Long totalFileUpload,
	                             Long totalSubscriptionPlan, 
	                             Long totalPayment,
	                             Long totalPaymentUserStatus)
	                          
	    {
	    	this.totalAuth=totalAuth; 
	        this.totalStudents = totalStudents;
	        this.totalRecuriters = totalRecuriters;
	        this.totalJobPosts = totalJobPosts;
	        this.totalApplications = totalApplications;
	        this.totalAdmins = totalAdmins;
	        this.totalEmails = totalEmails;
	        this.totalFileUpload = totalFileUpload;
	        this.totalSubscriptionPlan=totalSubscriptionPlan;
	        this.totalPayment=totalPayment;
	        this.totalPaymentUserStatus=totalPaymentUserStatus;
	    }
	
}
	
	//public Long totalStudents;
	//public Long totalRecruiters;
	//public Long totalJobPosts;
	//public Long totalApplications;
       // public Long totalAdmins;
	//public String totalFileUpload;
	//public String totalEmails;
	
	
	
	




	
	
	
	

