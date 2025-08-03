package com.example.DTO;



	

	import java.time.LocalDateTime;

	public class UserPaymentStatusDTO {

	    private Long id;
	    private Long userId;
	    private Long planId;
	    private LocalDateTime subscriptionStart;
	    private LocalDateTime subscriptionEnd;
	    private String status;

	    public UserPaymentStatusDTO() {}

	    public UserPaymentStatusDTO(Long id, Long userId, Long planId,
	                                LocalDateTime subscriptionStart,
	                                LocalDateTime subscriptionEnd,
	                                String status) {
	        this.id = id;
	        this.userId = userId;
	        this.planId = planId;
	        this.subscriptionStart = subscriptionStart;
	        this.subscriptionEnd = subscriptionEnd;
	        this.status = status;
	    }

	    // ✅ Getters and Setters
	    public Long getId() {
	        return id;
	    }
	    public void setId(Long id) {
	        this.id = id;
	    }

	    public Long getUserId() {
	        return userId;
	    }
	    public void setUserId(Long userId) {
	        this.userId = userId;
	    }

	    public Long getPlanId() {
	        return planId;
	    }
	    public void setPlanId(Long planId) {
	        this.planId = planId;
	    }

	    public LocalDateTime getSubscriptionStart() {
	        return subscriptionStart;
	    }
	    public void setSubscriptionStart(LocalDateTime subscriptionStart) {
	        this.subscriptionStart = subscriptionStart;
	    }

	    public LocalDateTime getSubscriptionEnd() {
	        return subscriptionEnd;
	    }
	    public void setSubscriptionEnd(LocalDateTime subscriptionEnd) {
	        this.subscriptionEnd = subscriptionEnd;
	    }

	    public String getStatus() {
	        return status;
	    }
	    public void setStatus(String status) {
	        this.status = status;
	    }
	}


