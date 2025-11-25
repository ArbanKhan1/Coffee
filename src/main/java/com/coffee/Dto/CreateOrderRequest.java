package com.coffee.Dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CreateOrderRequest {
    private Long customerId;
    private Long coffeeId;
    private List<Long> addOnId;
}
