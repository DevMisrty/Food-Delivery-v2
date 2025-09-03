package com.spring.multivendorfooddeliveryappv2.controller;

import com.spring.multivendorfooddeliveryappv2.Service.CustomerService;
import com.spring.multivendorfooddeliveryappv2.dto.CustomerLoginRequestDto;
import com.spring.multivendorfooddeliveryappv2.model.Customer;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
@AllArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/add")
    public Customer addNewCustomer(@RequestBody CustomerLoginRequestDto requestDto){
       return customerService.addNewCustomer(requestDto);
    }

    @GetMapping("/{email}")
    public Customer getCustomerDetails(@PathVariable String email) throws Exception {
        Customer customer = customerService.getCustomerByEmail(email);
        if (customer == null) {
            throw new Exception("No such user found");
        }
        return customer;
    }

    @PostMapping("/{email}")
    public Customer updateDetails(@RequestBody CustomerLoginRequestDto requestDto, @PathVariable String email){
       return customerService.updateCustomer(requestDto,email);
    }
}
