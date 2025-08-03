package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import com.razorpay.Utils;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.services.RazorPayService;
import com.razorpay.RazorpayClient;

import io.jsonwebtoken.SignatureException;
@RestController
@RequestMapping("/api/rozorpays")
public class RozorpayController {
	
	@Autowired
	private RazorPayService razorPayService;
	@PostMapping("payment/wehook")
	public  ResponseEntity<String>handleWebhook(@RequestBody String payLoad,@RequestHeader("X-Rozorpay-Signature")String Signature){
		
		//String secret="YOUR_WEBHOOK_SECRET";
		//try {
			//RazorpayClient.verifywebhookSignature(payLoad, Signature, secret);

			
		//} catch (SignatureException  e) {
			//return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid signture");
		//}
		//return ResponseEntity.ok("webhook received");
		
	//}
		

		String secret = "YOUR_WEBHOOK_SECRET";
		try {
		    boolean isValid = Utils.verifyWebhookSignature(payLoad, Signature, secret);

		    if (!isValid) {
		        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid signature");
		    }

		} catch (Exception e) {
		    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid signature");
		}

		return ResponseEntity.ok("Webhook received");
	}
	@PostMapping("create-order")
	public ResponseEntity<String>createOrder(@RequestParam Double amount,@RequestParam String currency,@RequestParam String receipt){
		
		try {
			String orderJson = razorPayService.createOrder(amount,currency,receipt);
			return ResponseEntity.ok(orderJson);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Faild to createorder");
		}
		
	}

}
