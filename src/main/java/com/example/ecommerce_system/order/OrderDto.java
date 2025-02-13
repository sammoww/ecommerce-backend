package com.example.ecommerce_system.order;

import com.example.ecommerce_system.payment.PaymentEnum;
import lombok.Data;

@Data
public class OrderDto {
    private Long id;
    private String user;
    private String product;
    private PaymentEnum payment;

}
