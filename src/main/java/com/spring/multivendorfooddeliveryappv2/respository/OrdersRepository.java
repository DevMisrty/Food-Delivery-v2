package com.spring.multivendorfooddeliveryappv2.respository;

import com.spring.multivendorfooddeliveryappv2.model.OrderStatus;
import com.spring.multivendorfooddeliveryappv2.model.Orders;
import org.springframework.data.domain.Limit;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrdersRepository extends ListCrudRepository<Orders,Long> {
    List<Orders> findByStatus(OrderStatus status, Limit limit);

    List<Orders> findByStatus(OrderStatus orderStatus);
}
