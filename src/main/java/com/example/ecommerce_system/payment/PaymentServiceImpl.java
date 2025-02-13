package com.example.ecommerce_system.payment;

import com.example.ecommerce_system.order.Order;
import com.example.ecommerce_system.order.OrderRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@AllArgsConstructor
public class PaymentServiceImpl implements PaymentService{
    private final OrderRepo orderRepo;
    private final PaymentRepo paymentRepo;

    @Override
    public String doPayment(Long orderId) {
        Order order = orderRepo.findById(orderId).orElseThrow(()-> new EntityNotFoundException("Order id not found"));
        if (order.getPayment() != null && order.getPayment().getStatus() == PaymentEnum.SUCCESS){
            return "Payment completed.";
        }
        Payment payment = new Payment(order);
        payment.setStatus(PaymentEnum.SUCCESS);
        paymentRepo.save(payment);

        return "Payment Successful for Order id: "+ orderId;
    }

    @Override
    public List<Payment> getPayments(Long orderId) {
        return paymentRepo.findAllById(Collections.singleton(orderId));
    }
}
