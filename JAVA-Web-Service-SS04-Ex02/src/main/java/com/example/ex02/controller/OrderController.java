package com.example.ex02.controller;

import com.example.ex02.model.Order;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class OrderController {
    @PostMapping("/orders")
    public Order createOrder(@RequestBody  Order order) {
       String orderId = UUID.randomUUID().toString();
       order.setOrderId(orderId);
       return order;
    }
}
