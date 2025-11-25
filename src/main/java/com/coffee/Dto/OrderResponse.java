package com.coffee.Dto;

import com.coffee.enums.OrderStatus;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OrderResponse {
    private Long orderId;
    private String customer;
    private String coffee;
    private List<String> addOns;
    private double totalPrice;
    private OrderStatus status;
}
