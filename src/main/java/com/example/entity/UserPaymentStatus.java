package com.example.entity;

//import java.time.LocalDate;
//
//import javax.persistence.Entity;
//import javax.persistence.GeneratedValue;
//import javax.persistence.GenerationType;
//import javax.persistence.Id;
//import javax.persistence.Table;
//
//import com.example.Enum.PaidStatus;
//@Entity
//@Table(name="user_payment_status")
//
//public class UserPaymentStatus {
//	@Id
//	@GeneratedValue(strategy=GenerationType.IDENTITY)
//	private Long id;
//	private Long planId;
//	private Long userId;
//	private LocalDate subscriptionStart;
//	private LocalDate subscriptionEnd;
//	private PaidStatus status;
//
//	public UserPaymentStatus(){} 
//	public UserPaymentStatus(Long id,Long planId,Long userId,LocalDate subscriptionStart,LocalDate subscriptionEnd,PaidStatus status) {
//		this.id=id;
//		this.planId=planId;
//		this.userId=userId;
//		this.subscriptionStart=subscriptionStart;
//		this.subscriptionEnd=subscriptionEnd;
//		this.status=status;
//		
//	}
//	
//
//
//	public PaidStatus getStatus() {
//		return status;
//	}
//	public void setStatus(PaidStatus status) {
//		this.status = status;
//	}
//	public Long getId() {
//		return id;
//	}
//	public void setId(Long id) {
//		this.id = id;
//	}
//	public Long getPlanId() {
//		return planId;
//	}
//	public void setPlanId(Long planId) {
//		this.planId = planId;
//	}
//	public Long getUserId() {
//		return userId;
//	}
//	public void setUserId(Long userId) {
//		this.userId = userId;
//	}
//	public LocalDate getSubscriptionStart() {
//		return subscriptionStart;
//	}
//	public void setSubscriptionStart(LocalDate subscriptionStart) {
//		this.subscriptionStart = subscriptionStart;
//	}
//	public LocalDate getSubscriptionEnd() {
//		return subscriptionEnd;
//	}
//	public void setSubscriptionEnd(LocalDate subscriptionEnd) {
//		this.subscriptionEnd = subscriptionEnd;
//	}
//	
//	
//	
//
//}

import java.time.LocalDateTime;
import javax.persistence.*;

@Entity
@Table(name = "user_payment_status")
public class UserPaymentStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "plan_id", nullable = false)
    private Long planId;

    @Column(name = "subscription_start")
    private LocalDateTime subscriptionStart;

    @Column(name = "subscription_end")
    private LocalDateTime subscriptionEnd;

    @Column(name = "status")
    private String status;

    // ✅ Default Constructor
    public UserPaymentStatus() {}

    // ✅ Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getPlanId() { return planId; }
    public void setPlanId(Long planId) { this.planId = planId; }

    public LocalDateTime getSubscriptionStart() { return subscriptionStart; }
    public void setSubscriptionStart(LocalDateTime subscriptionStart) { this.subscriptionStart = subscriptionStart; }

    public LocalDateTime getSubscriptionEnd() { return subscriptionEnd; }
    public void setSubscriptionEnd(LocalDateTime subscriptionEnd) { this.subscriptionEnd = subscriptionEnd; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}



