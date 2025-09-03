package com.spring.multivendorfooddeliveryappv2.Service.implementation;

import com.spring.multivendorfooddeliveryappv2.Service.CustomerService;
import com.spring.multivendorfooddeliveryappv2.dto.CustomerLoginRequestDto;
import com.spring.multivendorfooddeliveryappv2.model.Customer;
import com.spring.multivendorfooddeliveryappv2.model.Users;
import com.spring.multivendorfooddeliveryappv2.respository.CustomerRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final ModelMapper modelMapper;

    @Override
    public Customer addNewCustomer(CustomerLoginRequestDto requestDto) {
        Customer customer =  modelMapper.map(requestDto, Customer.class);
        Users users = modelMapper.map(requestDto, Users.class);
        customer.setUsers(users);
        return customerRepository.save(customer);
    }

    @Override
    public Customer getCustomerByEmail(String email) {
        return customerRepository.findByUsers_Email(email);
    }

    @Override
    public Customer updateCustomer(CustomerLoginRequestDto requestDto, String email) {
        if(!customerRepository.existsByUsers_Email(email)){
            return null;
        }
        Customer customer = customerRepository.findByUsers_Email(email);
        Users users = modelMapper.map(requestDto, Users.class);
        users.setId(customer.getUsers().getId());

        customer.setPhoneNumber(requestDto.getPhoneNumber());
        customer.setAddress(requestDto.getAddress());
        customer.setUsers(users);
        return customerRepository.save(customer);
    }

    @Override
    public Customer getCustomerById(Long customerId) {
        return customerRepository.findById(customerId).orElseThrow();
    }
}
