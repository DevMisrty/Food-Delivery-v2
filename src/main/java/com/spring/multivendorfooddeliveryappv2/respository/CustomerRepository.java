package com.spring.multivendorfooddeliveryappv2.respository;

import com.spring.multivendorfooddeliveryappv2.model.Customer;
import org.springframework.data.repository.ListCrudRepository;

public interface CustomerRepository extends ListCrudRepository<Customer,Long> {
    Customer findByUsers_Email(String usersEmail);

    boolean existsByUsers_Email(String usersEmail);
}
