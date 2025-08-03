package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.InvoiceDTO;

import com.example.entity.Invoice;
import com.example.services.BillingService;
import com.example.services.RazorPayService;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.DTO.InvoiceDTO;
import com.example.entity.Invoice;
import com.example.services.BillingService;
import com.example.services.RazorPayService;

import java.util.List;

@RestController
@RequestMapping("/api/invoice")
public class BillingController {

    @Autowired
    private BillingService billingService;

    @Autowired
    private RazorPayService razorPayService;

    // ✅ Create Invoice & Payment
    @PostMapping("/pay")
    public ResponseEntity<Invoice> payForService(@RequestBody InvoiceDTO dto) {
        return ResponseEntity.ok(billingService.createInvoice(dto));
    }

    // ✅ Get Invoice History by Email
    @GetMapping("/history/{email}")
    public ResponseEntity<List<Invoice>> getHistory(@PathVariable String email) {
        return ResponseEntity.ok(billingService.getInvoice(email));
    }

    // ✅ Create Razorpay Order
    @PostMapping("/create-order")
    public ResponseEntity<String> createOrder(@RequestBody Double amount) {
        String order = razorPayService.createOrder(amount, "INR", "rcpt-" + System.currentTimeMillis());
        return ResponseEntity.ok(order);
    }
}
