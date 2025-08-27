package com.jobPortal.job_portal.Controller;

//import java.security.SignatureException;

import com.jobPortal.job_portal.Service.RazorPayService;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/razorpay")
public class RazorPayController {

    @Autowired
    private RazorPayService razorPayService;

    @PostMapping("/payment/webhook")
    public ResponseEntity<String> handleWebhook( @RequestBody String payLoad,
            @RequestHeader("x-razorpay-signature") String signature) {

        String secret = "YOUR_WEBHOOK_SECRET"; 

        try {
            Utils.verifyWebhookSignature(payLoad, signature, secret);
        } catch (RazorpayException e) {
			e.printStackTrace();
		}

        return ResponseEntity.ok("Webhook received");
    }

    @PostMapping("create-order")
    public ResponseEntity<String> createOrder( @RequestParam Double amount, @RequestParam String currency,
            @RequestParam String receipt) {

        try {
            String orderJson = razorPayService.createOrder(amount, currency, receipt);
            return ResponseEntity.ok(orderJson);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to create order");
        }
    }
}

