package com.spring.multivendorfooddeliveryappv2.Service;

import com.spring.multivendorfooddeliveryappv2.dto.CustomerLoginRequestDto;
import com.spring.multivendorfooddeliveryappv2.model.Customer;

public interface CustomerService {
    Customer addNewCustomer(CustomerLoginRequestDto requestDto);

    Customer getCustomerByEmail(String email);

    Customer updateCustomer(CustomerLoginRequestDto requestDto, String email);

    Customer getCustomerById(Long customer);
}
