package com.ecommerce.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "orders") // "order" is a reserved keyword in SQL
@Data
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String address;
    private String phoneNumber;
    private LocalDate deliveryDate;

    @Column(columnDefinition = "TEXT")
    private String orderDetails; // JSON string of cart items for simplicity

    private String status; // PENDING, CONFIRMED
}
