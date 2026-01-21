package com.ecommerce.backend.service;

import com.ecommerce.backend.entity.Order;
import com.ecommerce.backend.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private EmailService emailService;

    public Order placeOrder(Order order) {
        order.setStatus("CONFIRMED");
        Order savedOrder = orderRepository.save(order);

        // Send Email (Async or Sync - here Sync for simplicity)
        // In real app, handle exceptions or use @Async
        try {
            String subject = "Order Confirmation #" + savedOrder.getId();
            String body = "Hi " + savedOrder.getCustomerName() + ",\n\n" +
                    "Your order has been placed successfully!\n" +
                    "Order Details:\n" + savedOrder.getOrderDetails() + "\n\n" +
                    "Delivery Address: " + savedOrder.getAddress() + "\n" +
                    "Expected Delivery: " + savedOrder.getDeliveryDate();

            // Send to admin (for confirmation) and user (optional, here sending to admin
            // placeholder)
            emailService.sendOrderConfirmation("admin@example.com", "New Order Received: " + subject, body);
        } catch (Exception e) {
            System.err.println("Failed to send email: " + e.getMessage());
        }

        return savedOrder;
    }
}
