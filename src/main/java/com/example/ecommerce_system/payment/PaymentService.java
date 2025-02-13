package com.example.ecommerce_system.payment;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface PaymentService {
    String doPayment(Long orderId);
    List<Payment> getPayments(Long orderId);
}