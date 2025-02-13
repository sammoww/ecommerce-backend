package com.example.ecommerce_system.order;

import com.example.ecommerce_system.payment.Payment;
import lombok.AllArgsConstructor;
import org.apache.coyote.Response;
import org.apache.tomcat.util.codec.binary.StringUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/API/V1")
@AllArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/saveOrder")
    public ResponseEntity<String> saveOrder(@RequestBody Order order){
        return ResponseEntity.ok(orderService.saveOrder(order));
    }

    @GetMapping("/orders")
    public List<OrderDto> getOrders(){
        return orderService.getOrders();
    }

}
