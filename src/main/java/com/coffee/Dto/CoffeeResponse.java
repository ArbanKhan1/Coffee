package com.coffee.Dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CoffeeResponse {
    private Long id;
    private String name;
    private Double basePrice;
}
