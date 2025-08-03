package com.example.controller;

//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.actuate.autoconfigure.observation.ObservationProperties.Http;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RestController;
//import org.springframework.http.MediaType;
//import com.example.services.InvoiceService;
//
//
//
//	
//
//	
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.example.services.InvoiceService;

//
//
//	@RestController
//
//	public class InvoiceController {
//		@Autowired
//		private InvoiceService invoiceService;
//		private Object pdfBytes;
//
//		
//		ResponseEntity<byte[]>downloadInvoice(@PathVariable String subscriptionPlan)throws Exception{
//			byte[] pdfBytes = invoiceService.generateInvoice(subscriptionPlan);
//
//
//			HttpHeaders headers = new HttpHeaders();
//			headers.setContentType(MediaType.APPLICATION_PDF);
//			headers.setContentDispositionFormData("Attachement","Invoice_pdf");
//			return new ResponseEntity<>(pdfBytes,headers,HttpStatus.OK);
//		}
//	}
//
//
//


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.services.InvoiceService;

@RestController
public class InvoiceController {

    @Autowired
    private InvoiceService invoiceService;

    @GetMapping("/invoice/download/{subscriptionPlan}")
    public ResponseEntity<byte[]> downloadInvoice(@PathVariable String subscriptionPlan) throws Exception {
        byte[] pdfBytes = invoiceService.generateInvoice(subscriptionPlan);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "Invoice.pdf");

        return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
    }
}

