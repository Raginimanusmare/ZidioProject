//////package com.example.DTO;
//////
////////import java.time.LocalDateTime;
////////
////////import org.bouncycastle.asn1.dvcs.ServiceType;
////////
////////import com.example.Enum.PaymentStatus;
////////import com.example.Enum.PaymentType;
////////
////////import jakarta.persistence.GeneratedValue;
////////import jakarta.persistence.GenerationType;
////////import jakarta.persistence.Id;
////////
////////public class InvoiceDTO {
////////
//////////	@Id
////////	//@GeneratedValue(strategy = GenerationType.IDENTITY)
////////	public Long id;
////////	public String userEmail;
////////	public ServiceType serviceType;
////////	public Double amount;
////////	public LocalDateTime purchaseDate=LocalDateTime.now();
////////	public PaymentType paymentMethod;
////////	public PaymentStatus status;
////////	public String invoiceNumber;
////////	public String invoiceDownloadUrl;
////////	public String subscriptionPlan;
////////	
////////	
////////	public InvoiceDTO() {}
////////	public InvoiceDTO(Long id, String userEmail, ServiceType serviceType, Double amount, LocalDateTime purchaseDate,
////////			PaymentType paymentMethod, PaymentStatus status,String invoiceNumber,String invoiceDownloadUrl,String subscriptionPlan) {
////////		
////////		this.id = id;
////////		this.userEmail = userEmail;
////////		this.serviceType = serviceType;
////////		this.amount = amount;
////////		this.purchaseDate = purchaseDate;
////////		this.paymentMethod = paymentMethod;
////////		this.status = status;
////////		this.invoiceNumber=invoiceNumber;
////////		this.invoiceDownloadUrl=invoiceDownloadUrl;
////////		this.subscriptionPlan=subscriptionPlan;
////////		
////////		
////////	}
////////	public Long getId() {
////////		return id;
////////	}
////////	public void setId(Long id) {
////////		this.id = id;
////////	}
////////	public String getUserEmail() {
////////		return userEmail;
////////	}
////////	public void setUserEmail(String userEmail) {
////////		this.userEmail = userEmail;
////////	}
////////	public ServiceType getServiceType() {
////////		return serviceType;
////////	}
////////	public void setServiceType(ServiceType serviceType) {
////////		this.serviceType = serviceType;
////////	}
////////	public Double getAmount() {
////////		return amount;
////////	}
////////	public void setAmount(Double amount) {
////////		this.amount = amount;
////////	}
////////	public LocalDateTime getPurchaseDate() {
////////		return purchaseDate;
////////	}
////////	public void setPurchaseDate(LocalDateTime purchaseDate) {
////////		this.purchaseDate = purchaseDate;
////////	}
////////	public PaymentType getPaymentMethod() {
////////		return paymentMethod;
////////	}
////////	public void setPaymentMethod(PaymentType paymentMethod) {
////////		this.paymentMethod = paymentMethod;
////////	}
////////	public PaymentStatus getStatus() {
////////		return status;
////////	}
////////	public void setStatus(PaymentStatus status) {
////////		this.status = status;
////////	}
////////	public String getInvoiceNumber() {
////////		return invoiceNumber;
////////	}
////////	public void setInvoiceNumber(String invoiceNumber) {
////////		this.invoiceNumber = invoiceNumber;
////////	}
////////	public String getInvoiceDownloadUrl() {
////////		return invoiceDownloadUrl;
////////	}
////////	public void setInvoiceDownloadUrl(String invoiceDownloadUrl) {
////////		this.invoiceDownloadUrl = invoiceDownloadUrl;
////////	}
////////	public String getSubscriptionPlan() {
////////		return subscriptionPlan;
////////	}
////////	public void setSubscriptionPlan(String subscriptionPlan) {
////////		this.subscriptionPlan = subscriptionPlan;
////////	}
////////	
////////	
////////}
//////
//////
//////import java.time.LocalDateTime;
//////import com.example.Enum.PaymentStatus;
//////import com.example.Enum.PaymentType;
//////
//////public class InvoiceDTO {
//////
//////    private Long id;
//////    private String userEmail;
//////    private String serviceType;   // Changed from BouncyCastle to String
//////    private Double amount;
//////    private LocalDateTime purchaseDate = LocalDateTime.now();
//////    private PaymentType paymentMethod;
//////    private PaymentStatus status;
//////    private String invoiceNumber;
//////    private String invoiceDownloadUrl;
//////    private String subscriptionPlan;
//////    
//////   
//////
//////    public InvoiceDTO() {}
//////
//////    public InvoiceDTO(Long id, String userEmail, String serviceType, Double amount, 
//////                      LocalDateTime purchaseDate, PaymentType paymentMethod, 
//////                      PaymentStatus status, String invoiceNumber, 
//////                      String invoiceDownloadUrl, String subscriptionPlan) {
//////        this.id = id;
//////        this.userEmail = userEmail;
//////        this.serviceType = serviceType;
//////        this.amount = amount;
//////        this.purchaseDate = purchaseDate;
//////        this.paymentMethod = paymentMethod;
//////        this.status = status;
//////        this.invoiceNumber = invoiceNumber;
//////        this.invoiceDownloadUrl = invoiceDownloadUrl;
//////        this.subscriptionPlan = subscriptionPlan;
//////    }
//////
//////    public Long getId() { return id; }
//////    public void setId(Long id) { this.id = id; }
//////
//////    public String getUserEmail() { return userEmail; }
//////    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
//////
//////    public String getServiceType() { return serviceType; }
//////    public void setServiceType(String serviceType) { this.serviceType = serviceType; }
//////
//////    public Double getAmount() { return amount; }
//////    public void setAmount(Double amount) { this.amount = amount; }
//////
//////    public LocalDateTime getPurchaseDate() { return purchaseDate; }
//////    public void setPurchaseDate(LocalDateTime purchaseDate) { this.purchaseDate = purchaseDate; }
//////
//////    public PaymentType getPaymentMethod() { return paymentMethod; }
//////    public void setPaymentMethod(PaymentType paymentMethod) { this.paymentMethod = paymentMethod; }
//////
//////    public PaymentStatus getStatus() { return status; }
//////    public void setStatus(PaymentStatus status) { this.status = status; }
//////
//////    public String getInvoiceNumber() { return invoiceNumber; }
//////    public void setInvoiceNumber(String invoiceNumber) { this.invoiceNumber = invoiceNumber; }
//////
//////    public String getInvoiceDownloadUrl() { return invoiceDownloadUrl; }
//////    public void setInvoiceDownloadUrl(String invoiceDownloadUrl) { this.invoiceDownloadUrl = invoiceDownloadUrl; }
//////
//////    public String getSubscriptionPlan() { return subscriptionPlan; }
//////    public void setSubscriptionPlan(String subscriptionPlan) { this.subscriptionPlan = subscriptionPlan; }
//////}
//////
////package com.example.DTO;
////
////import java.math.BigDecimal;
////import java.time.LocalDateTime;
////
////import com.example.Enum.PaymentStatus;
////import com.example.Enum.PaymentType;
////
////public class InvoiceDTO {
////
////    private Long id;
////    private String userEmail;
////    private String serviceType;       // Changed to String
////    private BigDecimal amount;        // Changed to BigDecimal
////    private LocalDateTime purchaseDate = LocalDateTime.now();
////    private PaymentType paymentMethod;
////    private PaymentStatus status;
////    private String invoiceNumber;
////    private String invoiceDownloadUrl;
////    private String subscriptionPlan;
////
////    public InvoiceDTO() {}
////
////    public InvoiceDTO(Long id, String userEmail, String serviceType, BigDecimal amount, 
////                      LocalDateTime purchaseDate, PaymentType paymentMethod, PaymentStatus status,
////                      String invoiceNumber, String invoiceDownloadUrl, String subscriptionPlan) {
////        this.id = id;
////        this.userEmail = userEmail;
////        this.serviceType = serviceType;
////        this.amount = amount;
////        this.purchaseDate = purchaseDate;
////        this.paymentMethod = paymentMethod;
////        this.status = status;
////        this.invoiceNumber = invoiceNumber;
////        this.invoiceDownloadUrl = invoiceDownloadUrl;
////        this.subscriptionPlan = subscriptionPlan;
////    }
////
////    // Getters & Setters
////    public Long getId() { return id; }
////    public void setId(Long id) { this.id = id; }
////
////    public String getUserEmail() { return userEmail; }
////    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
////
////    public String getServiceType() { return serviceType; }
////    public void setServiceType(String s
////
//package com.example.DTO;
//
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//
//import com.example.Enum.PaymentStatus;
//import com.example.Enum.PaymentType;
//
//public class InvoiceDTO {
//
//    private Long id;
//    private String userEmail;
//    private String serviceType;       // Changed to String
//    private BigDecimal amount;        // Changed to BigDecimal
//    private LocalDateTime purchaseDate = LocalDateTime.now();
//    private PaymentType paymentMethod;
//    private PaymentStatus status;
//    private String invoiceNumber;
//    private String invoiceDownloadUrl;
//    private String subscriptionPlan;
//
//    public InvoiceDTO() {}
//
//    public InvoiceDTO(Long id, String userEmail, String serviceType, BigDecimal amount, 
//                      LocalDateTime purchaseDate, PaymentType paymentMethod, PaymentStatus status,
//                      String invoiceNumber, String invoiceDownloadUrl, String subscriptionPlan) {
//        this.id = id;
//        this.userEmail = userEmail;
//        this.serviceType = serviceType;
//        this.amount = amount;
//        this.purchaseDate = purchaseDate;
//        this.paymentMethod = paymentMethod;
//        this.status = status;
//        this.invoiceNumber = invoiceNumber;
//        this.invoiceDownloadUrl = invoiceDownloadUrl;
//        this.subscriptionPlan = subscriptionPlan;
//    }
//
//    // Getters & Setters
//    public Long getId() { return id; }
//    public void setId(Long id) { this.id = id; }
//
//    public String getUserEmail() { return userEmail; }
//    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
//
//    public String getServiceType() { return serviceType; }
//    public void setServiceType(String serviceType) { this.serviceType = serviceType; }
//
//    public long getAmount() { return amount; }
//    public void setAmount(BigDecimal amount) { this.amount = amount; }
//
//    public LocalDateTime getPurchaseDate() { return purchaseDate; }
//    public void setPurchaseDate(LocalDateTime purchaseDate) { this.purchaseDate = purchaseDate; }
//
//    public PaymentType getPaymentMethod() { return paymentMethod; }
//    public void setPaymentMethod(PaymentType paymentMethod) { this.paymentMethod = paymentMethod; }
//
//    public PaymentStatus getStatus() { return status; }
//    public void setStatus(PaymentStatus status) { this.status = status; }
//
//    public String getInvoiceNumber() { return invoiceNumber; }
//    public void setInvoiceNumber(String invoiceNumber) { this.invoiceNumber = invoiceNumber; }
//
//    public String getInvoiceDownloadUrl() { return invoiceDownloadUrl; }
//    public void setInvoiceDownloadUrl(String invoiceDownloadUrl) { this.invoiceDownloadUrl = invoiceDownloadUrl; }
//
//    public String getSubscriptionPlan() { return subscriptionPlan; }
//    public void setSubscriptionPlan(String subscriptionPlan) { this.subscriptionPlan = subscriptionPlan; }
//}
package com.example.DTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.Enum.PaymentStatus;
import com.example.Enum.PaymentType;

public class InvoiceDTO {

    private Long id;
    private String userEmail;
    private String serviceType;       // Changed to String
    private BigDecimal amount;        // Changed to BigDecimal
    private LocalDateTime purchaseDate = LocalDateTime.now();
    private PaymentType paymentMethod;
    private PaymentStatus status;
    private String invoiceNumber;
    private String invoiceDownloadUrl;
    private String subscriptionPlan;

    public InvoiceDTO() {}

    public InvoiceDTO(Long id, String userEmail, String serviceType, BigDecimal amount, 
                      LocalDateTime purchaseDate, PaymentType paymentMethod, PaymentStatus status,
                      String invoiceNumber, String invoiceDownloadUrl, String subscriptionPlan) {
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

    // Getters & Setters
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
