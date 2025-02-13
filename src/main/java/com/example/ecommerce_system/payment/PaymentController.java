package com.example.ecommerce_system.payment;

import lombok.AllArgsConstructor;
import org.apache.tomcat.util.codec.binary.StringUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/API/V1")
@AllArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping("/payment/{orderId}")
    public ResponseEntity<String> doPayment(@PathVariable Long orderId){
        return ResponseEntity.ok(paymentService.doPayment(orderId));
    }

    @GetMapping("/payments/{orderId}")
    public List<Payment> getPayments(@PathVariable Long orderId){
        return paymentService.getPayments(orderId);
    }
}
