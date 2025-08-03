package com.example.services;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import org.apache.tomcat.util.http.fileupload.ByteArrayOutputStream;
import org.eclipse.angus.mail.util.UUDecoderStream;
import org.springframework.beans.factory.annotation.Autowired;

import com.example.entity.SubscriptionPlan;
import com.example.repository.InvoiceRepository;
import com.example.repository.SubscriptionPlanRepository;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfStructTreeController.returnType;
import com.itextpdf.text.pdf.PdfWriter;

//public class InvoiceService {
//
//	@Autowired
//	private InvoiceRepository invoiceRepository;
//	@Autowired
//	private SubscriptionPlanRepository subscriptionPlanRepository;
//	 
//	public byte[]generateInvoice(Long subscriptionId){
//		Optional<SubscriptionPlan> sub= subscriptionPlanRepository.findById(subscriptionId);
//		
//		ByteArrayOutputStream baos = new ByteArrayOutputStream();
//		Document document = new Document();
//		try {
//			
//			PdfWriter.getInstance(document, baos)
//		} catch ( DocumentException e) {
//			e.printStackTrace();
//			// TODO: handle exception
//		}
//		document.open();
//		
//		document.addTitle("Zidio_Connection_Invoice");
//		
//		document.add(new Paragraph("Invoice",FontFactory.getFont(FontFactory.HELVETICA_BOLD,20)));
//		document.add(new Paragraph("Invoice number: ZIDIO"+UUID.randomUUID()));
//		document.add(new Paragraph("Issued Date"+LocalDate.now()));
//		document.add(new Paragraph("Email: " + sub.getUserEmail()));
//		document.add(new Paragraph("Service Type: " + sub.getServiceType()));
//		document.add(new Paragraph("Amount: " + sub.getAmount()));
//
//
//		document.close();
//		return baos.toByteArray();
//		
//		
//		
//		
//		
//		
//		
//		
//		
//		
//		
//		
//	}
//}


import org.springframework.stereotype.Service;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

@Service
public class InvoiceService {

    public byte[] generateInvoice(String subscriptionPlan) throws Exception {
        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        PdfWriter.getInstance(document, out);
        document.open();

        // ✅ Example content
        document.add(new Paragraph("Invoice"));
        document.add(new Paragraph("Subscription Plan: " + subscriptionPlan));
        document.add(new Paragraph("Amount: 1000"));
        document.add(new Paragraph("Status: PAID"));

        document.close();
        return out.toByteArray();
    }
}

