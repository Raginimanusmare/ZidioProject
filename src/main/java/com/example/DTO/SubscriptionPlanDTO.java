package com.example.DTO;



	


	public class SubscriptionPlanDTO {

	    private Long id;
	    private String name;
	    private Double price;
	    private String description;
	    private Integer durationInDays;
	    private String rozorpayOrderId;
	    private String rozorpayPaymentId;

	    public SubscriptionPlanDTO() {}

	    public SubscriptionPlanDTO(Long id, String name, Double price, String description, 
	                               Integer durationInDays, String rozorpayOrderId, String rozorpayPaymentId) {
	        this.id = id;
	        this.name = name;
	        this.price = price;
	        this.description = description;
	        this.durationInDays = durationInDays;
	        this.rozorpayOrderId = rozorpayOrderId;
	        this.rozorpayPaymentId = rozorpayPaymentId;
	    }

	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public Double getPrice() {
	        return price;
	    }

	    public void setPrice(Double price) {
	        this.price = price;
	    }

	    public String getDescription() {
	        return description;
	    }

	    public void setDescription(String description) {
	        this.description = description;
	    }

	    public Integer getDurationInDays() {
	        return durationInDays;
	    }

	    public void setDurationInDays(Integer durationInDays) {
	        this.durationInDays = durationInDays;
	    }

	    public String getRozorpayOrderId() {
	        return rozorpayOrderId;
	    }

	    public void setRozorpayOrderId(String rozorpayOrderId) {
	        this.rozorpayOrderId = rozorpayOrderId;
	    }

	    public String getRozorpayPaymentId() {
	        return rozorpayPaymentId;
	    }

	    public void setRozorpayPaymentId(String rozorpayPaymentId) {
	        this.rozorpayPaymentId = rozorpayPaymentId;
	    }
	}


