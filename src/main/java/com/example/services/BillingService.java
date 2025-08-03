package com.example.services;

//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//
//import com.example.DTO.InvoiceDTO;
//import com.example.repository.InvoiceRepository;
//import com.razorpay.Invoice;
//
//public class BillingService {
//
//	@Autowired
//	private InvoiceRepository invoiceRepository;
//	
//	public Invoice creteInvoice(InvoiceDTO dto) {
//		Invoice invoice = new Invoice();
//		invoice.setId(dto.id);
//		invoice.setUserEmail(dto.userEmail);
//		invoice.setServiceType(dto.serviceType);
//		invoice.setAmonut(dto.amount);
//		invoice.setPaymentMethod(dto.paymentMethod);
//		invoice.setStatus(dto.status);
//		invoice.setPurchaseDate(dto.purchaseDate);
//		
//		
//		return invoiceRepository.save(invoice);
//		
//	}
//	public List<Invoice>getInvoice(String UserEmail){
//		return invoiceRepository.findByUserEmail(UserEmail);
//	}
//	
//	
//	
//	
//}


import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.DTO.InvoiceDTO;
import com.example.entity.Invoice;
import com.example.entity.Invoice;   

import com.example.repository.BillingServiceRepository;
import com.example.repository.InvoiceRepository;

//@Service
//public class BillingService {
//
//    @Autowired
//    private InvoiceRepository invoiceRepository;
//
//    public Invoice createInvoice(InvoiceDTO dto) {
//        Invoice invoice = new Invoice();
//        invoice.setUserEmail(dto.getUserEmail());
//        invoice.setServiceType(dto.getServiceType());
//        
//        // ✅ Convert Double to BigDecimal
//        if (dto.getAmount() != null) {
//            invoice.setAmount(BigDecimal.valueOf(dto.getAmount()));
//        }
//        
//        invoice.setPaymentMethod(dto.getPaymentMethod().name()); // if String is required
//        invoice.setStatus(dto.getStatus().name());              // if String is required
//        invoice.setPurchaseDate(dto.getPurchaseDate());
//
//        return invoiceRepository.save(invoice);
//    }
//
//    public List<Invoice> getInvoice(String userEmail) {
//        return invoiceRepository.findByUserEmail(userEmail);
//    }
//
//@Service
//public class BillingService {
//
//    @Autowired
//    private BillingServiceRepository invoiceRepository;
//
//    public Invice createInvoice(InvoiceDTO dto) {
//        Invoice invoice = new Invoice();
//        invoice.setUserEmail(dto.getUserEmail());
//        invoice.setServiceType(dto.getServiceType().name()); 
//        invoice.setAmount(BigDecimal.valueOf(dto.getAmount()));
//        invoice.setPaymentMethod(dto.getPaymentMethod().name());
//        invoice.setStatus(dto.getStatus().name());
//        invoice.setPurchaseDate(dto.getPurchaseDate());
//
//        return invoiceRepository.save(invoice);
//    }
//
//    public List<Invoice> getInvoice(String userEmail) {
//        return invoiceRepository.findByUserEmail(userEmail);
//    }
//

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;



@Service
public class BillingService {

    @Autowired
    private BillingServiceRepository billingServiceRepository;

    public Invoice createInvoice(InvoiceDTO dto) {
        Invoice invoice = new Invoice();
        invoice.setUserEmail(dto.getUserEmail());
       // invoice.setServiceType(dto.getServiceType().name());
        invoice.setServiceType(dto.getServiceType()); 

        invoice.setAmount(dto.getAmount());  

        invoice.setPaymentMethod(dto.getPaymentMethod());
        invoice.setStatus(dto.getStatus());
        invoice.setPurchaseDate(dto.getPurchaseDate());

        return  billingServiceRepository.save(invoice);
    }
    

    public List<Invoice> getInvoice(String userEmail) {
        return billingServiceRepository.findByUserEmail(userEmail); 
    }
}

