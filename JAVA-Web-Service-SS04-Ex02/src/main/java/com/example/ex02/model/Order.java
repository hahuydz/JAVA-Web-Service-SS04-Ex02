package com.example.ex02.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Order {
        private String orderId;
        private String customerName;
        private String address;
        private String productId;
        private int quantity;
}
