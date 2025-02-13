package com.example.ecommerce_system.order;

import com.example.ecommerce_system.payment.Payment;
import com.example.ecommerce_system.payment.PaymentEnum;
import com.example.ecommerce_system.payment.PaymentRepo;
import com.example.ecommerce_system.user.User;
import com.example.ecommerce_system.user.UserRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class OrderServiceImpl implements OrderService{
    private final OrderRepo orderRepo;
    private final PaymentRepo paymentRepo;
    private final UserRepo userRepo;

    @Override
    public String saveOrder(Order order) {
        orderRepo.save(order);

        Payment payment = new Payment(order);
        payment.setStatus(PaymentEnum.PENDING);
        paymentRepo.save(payment);

        return "Your order has been saved and your order id is: "+order.getId();
    }

    @Override
    public List<OrderDto> getOrders() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        System.out.println("*****************************");
        System.out.println("Logged-in username: " + username);
        System.out.println("*****************************");
        User user = userRepo.findUserByUsername(username).orElseThrow(()-> new EntityNotFoundException("User id does not exist"));

        List<Order> orders =  orderRepo.findByUser(user);
        List<OrderDto> orderDto = orders.stream().map(this::convertToDto).toList();
        return orderDto;
    }

    @Override
    public String modifyOrder(Long orderId) {
        Order order = orderRepo.findById(orderId).orElseThrow(()->new EntityNotFoundException("Order not found!"));
        return "No order id found. Please place order";
        }

    @Override
    public String deleteOrder(Long orderId) {
        Order order = orderRepo.findById(orderId).orElseThrow(()->new EntityNotFoundException("Order not found!"));
        if(order.getPayment().getStatus()== PaymentEnum.SUCCESS)
            return "Payment already confirmed. Order cannot be deleted.";
        orderRepo.deleteById(orderId);
        return "Order with id " + orderId + " has been deleted.";
    }

    @Override
    public OrderDto convertToDto(Order order) {
        OrderDto orderDto = new OrderDto();
        orderDto.setId(order.getId());
        orderDto.setUser(order.getUser().getUsername());
        orderDto.setProduct(order.getProduct().getItemName());
        orderDto.setPayment(order.getPayment().getStatus());
        return orderDto;
    }

}

