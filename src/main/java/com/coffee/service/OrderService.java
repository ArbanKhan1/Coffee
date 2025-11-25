package com.coffee.service;

import com.coffee.Dto.CreateOrderRequest;
import com.coffee.Dto.OrderResponse;
import com.coffee.entity.AddOn;
import com.coffee.entity.Coffee;
import com.coffee.entity.CoffeeOrder;
import com.coffee.entity.Customer;
import com.coffee.enums.OrderStatus;
import com.coffee.repository.AddOnRepository;
import com.coffee.repository.CoffeeOrderRepository;
import com.coffee.repository.CoffeeRepository;
import com.coffee.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    @Autowired
    private AddOnRepository addOnRepository;

    @Autowired
    private CoffeeRepository coffeeRepository;

    @Autowired
    private CoffeeOrderRepository coffeeOrderRepository;

    @Autowired
    private CustomerRepository customerRepository;

    public OrderResponse placeOrder(CreateOrderRequest request) {

        Customer customer = customerRepository
                .findById(request.getCustomerId())
                .orElseThrow(()->new RuntimeException("Customer not found"));

        Coffee coffee = coffeeRepository
                .findById(request.getCoffeeId())
                .orElseThrow(()->new RuntimeException("Coffee not found"));

        List<AddOn> addOns = addOnRepository.findAllById(request.getAddOnId());

        double total = coffee.getBasePrice() + addOns.stream().mapToDouble(AddOn::getPrice).sum();

        CoffeeOrder order = new CoffeeOrder();
        order.setCustomer(customer);
        order.setCoffee(coffee);
        order.setAddOns(addOns);
        order.setTotalPrice(total);
        order.setOrderStatus(OrderStatus.PLACED);

        coffeeOrderRepository.save(order);

        return mapToResponse(order);

    }


    private OrderResponse mapToResponse(CoffeeOrder o) {
        OrderResponse response = new OrderResponse();
        response.setOrderId(o.getId());
        response.setCustomer(o.getCustomer().getName());
        response.setCoffee(o.getCoffee().getName());
        response.setAddOns(o.getAddOns().stream().map(AddOn::getName).toList());
        response.setTotalPrice(o.getTotalPrice());
        response.setStatus(o.getOrderStatus());

        return response;
    }
}
