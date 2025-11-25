package com.coffee.service;

import com.coffee.Dto.CustomerRequest;
import com.coffee.Dto.CustomerResponse;
import com.coffee.entity.Customer;
import com.coffee.repository.CustomerRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public CustomerResponse addCustomer(CustomerRequest customerRequest) {
        Customer customer = new Customer();
        CustomerResponse response = new CustomerResponse();
        BeanUtils.copyProperties(customerRequest,customer);
        BeanUtils.copyProperties(customerRepository.save(customer),response);
        return response;
    }

}
