package com.example.ecommerce_system.order;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface OrderService {
    public String saveOrder(Order order);
    public List<OrderDto> getOrders();
    public String modifyOrder(Long orderId);
    public String deleteOrder(Long orderId);
    public OrderDto convertToDto(Order order);
}
