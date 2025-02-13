package com.example.ecommerce_system.order;

import com.example.ecommerce_system.payment.Payment;
import com.example.ecommerce_system.product.Product;
import com.example.ecommerce_system.user.User;
import com.example.ecommerce_system.user.UserResponseDto;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(nullable = false)
    private Long id;

    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name="product_id")
    private Product product;

    @OneToOne(mappedBy = "order")
    private Payment payment;

}
