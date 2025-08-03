//package com.example.entity;
//
//import java.time.LocalDateTime;
//import java.time.chrono.ChronoLocalDateTime;
//
//import javax.persistence.Entity;
//import javax.persistence.Table;
//
//import org.bouncycastle.asn1.dvcs.ServiceType;
//import org.hibernate.bytecode.internal.bytebuddy.PrivateAccessorException;
//
//import com.example.Enum.PaymentStatus;
//import com.example.Enum.PaymentType;
//
//import jakarta.annotation.Generated;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//
//@Entity
//@Table(name="invice")
//public class Invoice {
//
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private Long id;
//	private String userEmail;
//	private ServiceType serviceType;
//	private Double amount;
//	private LocalDateTime purchaseDate=LocalDateTime.now();
//	private PaymentType paymentMethod;
//	private PaymentStatus status;
//	private String invoiceNumber;
//	private String invoiceDownloadUrl;
//	private String subScriptionPlan;
//	
//	
//	public Invoice() {}
//	public Invoice(Long id, String userEmail, ServiceType serviceType, Double amount, LocalDateTime purchaseDate,
//			PaymentType paymentMethod, PaymentStatus status,String invoiceNumber,String invoiceDownloadUrl,String subScriptionPlan) {
//		
//		this.id = id;
//		this.userEmail = userEmail;
//		this.serviceType = serviceType;
//		this.amount = amount;
//		this.purchaseDate = purchaseDate;
//		this.paymentMethod = paymentMethod;
//		this.status = status;
//		this.invoiceNumber=invoiceNumber;
//		this.invoiceDownloadUrl=invoiceDownloadUrl;
//		this.subScriptionPlan=subScriptionPlan;
//		
//	}
//	public String getInvoiceNumber() {
//		return invoiceNumber;
//	}
//	public void setInvoiceNumber(String invoiceNumber) {
//		this.invoiceNumber = invoiceNumber;
//	}
//	public String getInvoiceDownloadUrl() {
//		return invoiceDownloadUrl;
//	}
//	public void setInvoiceDownloadUrl(String invoiceDownloadUrl) {
//		this.invoiceDownloadUrl = invoiceDownloadUrl;
//	}
//	public String getSubScriptionPlan() {
//		return subScriptionPlan;
//	}
//	public void setSubScriptionPlan(String subScriptionPlan) {
//		this.subScriptionPlan = subScriptionPlan;
//	}
//	public Long getId() {
//		return id;
//	}
//	public void setId(Long id) {
//		this.id = id;
//	}
//	public String getUserEmail() {
//		return userEmail;
//	}
//	public void setUserEmail(String userEmail) {
//		this.userEmail = userEmail;
//	}
//	public ServiceType getServiceType() {
//		return serviceType;
//	}
//	public void setServiceType(ServiceType serviceType) {
//		this.serviceType = serviceType;
//	}
//	public Double getAmount() {
//		return amount;
//	}
//	public void setAmount(Double amount) {
//		this.amount = amount;
//	}
//	public LocalDateTime getPurchaseDate() {
//		return purchaseDate;
//	}
//	public void setPurchaseDate(LocalDateTime purchaseDate) {
//		this.purchaseDate = purchaseDate;
//	}
//	public PaymentType getPaymentMethod() {
//		return paymentMethod;
//	}
//	public void setPaymentMethod(PaymentType paymentMethod) {
//		this.paymentMethod = paymentMethod;
//	}
//	public PaymentStatus getStatus() {
//		return status;
//	}
//	public void setStatus(PaymentStatus status) {
//		this.status = status;
//	}
//	
//	
//}
package com.example.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import javax.persistence.*;

import com.example.Enum.PaymentStatus;
import com.example.Enum.PaymentType;

@Entity
@Table(name = "invoice")
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String userEmail;

    @Column(nullable = false)
    private String serviceType;  // Changed to String (or create your own Enum)

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(nullable = false)
    private LocalDateTime purchaseDate = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentType paymentMethod;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status;

    private String invoiceNumber;
    private String invoiceDownloadUrl;
    private String subscriptionPlan;

    public Invoice() {}

    public Invoice(Long id, String userEmail, String serviceType, BigDecimal amount,
                   LocalDateTime purchaseDate, PaymentType paymentMethod,
                   PaymentStatus status, String invoiceNumber, 
                   String invoiceDownloadUrl, String subscriptionPlan) {
        this.id = id;
        this.userEmail = userEmail;
        this.serviceType = serviceType;
        this.amount = amount;
        this.purchaseDate = purchaseDate;
        this.paymentMethod = paymentMethod;
        this.status = status;
        this.invoiceNumber = invoiceNumber;
        this.invoiceDownloadUrl = invoiceDownloadUrl;
        this.subscriptionPlan = subscriptionPlan;
    }

    // ✅ Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public LocalDateTime getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(LocalDateTime purchaseDate) { this.purchaseDate = purchaseDate; }

    public PaymentType getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(PaymentType paymentMethod) { this.paymentMethod = paymentMethod; }

    public PaymentStatus getStatus() { return status; }
    public void setStatus(PaymentStatus status) { this.status = status; }

    public String getInvoiceNumber() { return invoiceNumber; }
    public void setInvoiceNumber(String invoiceNumber) { this.invoiceNumber = invoiceNumber; }

    public String getInvoiceDownloadUrl() { return invoiceDownloadUrl; }
    public void setInvoiceDownloadUrl(String invoiceDownloadUrl) { this.invoiceDownloadUrl = invoiceDownloadUrl; }

    public String getSubscriptionPlan() { return subscriptionPlan; }
    public void setSubscriptionPlan(String subscriptionPlan) { this.subscriptionPlan = subscriptionPlan; }
}

