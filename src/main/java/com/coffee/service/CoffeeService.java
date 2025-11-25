package com.coffee.service;

import com.coffee.Dto.CoffeeRequest;
import com.coffee.Dto.CoffeeResponse;
import com.coffee.entity.Coffee;
import com.coffee.repository.CoffeeRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CoffeeService {

    @Autowired
    private CoffeeRepository coffeeRepository;

    public CoffeeResponse addCoffee(CoffeeRequest coffeeRequest) {
        Coffee coffee = new Coffee();
        BeanUtils.copyProperties(coffeeRequest,coffee);
        CoffeeResponse response = new CoffeeResponse();
        BeanUtils.copyProperties(coffeeRepository.save(coffee),response);
        return response;
    }



}
