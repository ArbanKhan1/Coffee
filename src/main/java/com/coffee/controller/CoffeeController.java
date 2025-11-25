package com.coffee.controller;

import com.coffee.Dto.CoffeeRequest;
import com.coffee.Dto.CoffeeResponse;
import com.coffee.service.CoffeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/coffee")
public class CoffeeController {
    @Autowired
    private CoffeeService coffeeService;

    @PostMapping
    public CoffeeResponse addCoffee(@RequestBody CoffeeRequest coffeeRequest) {
        return coffeeService.addCoffee(coffeeRequest);
    }
}
