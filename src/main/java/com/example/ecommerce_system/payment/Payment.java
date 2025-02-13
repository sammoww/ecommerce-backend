package com.example.ecommerce_system.payment;

import com.example.ecommerce_system.order.Order;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name="payment")
@AllArgsConstructor
@NoArgsConstructor
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @OneToOne
    @JoinColumn(name="order_id")
    private Order order;

    @Enumerated(EnumType.STRING) //because in convertToDto in order, it was showing missing values for payment as payment status was 0 or 1.
    @Column(name="status")
    private PaymentEnum status = PaymentEnum.PENDING;

    public Payment(Order order){
        this.order=order;
    }
}
