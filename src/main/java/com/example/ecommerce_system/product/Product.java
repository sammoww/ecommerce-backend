package com.example.ecommerce_system.product;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(nullable = false)
    private Long id;

    @Column(name="item_name")
    private String itemName;

    @Column(name="item_price")
    private float itemPrice;
}
