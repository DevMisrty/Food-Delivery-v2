package com.spring.multivendorfooddeliveryappv2.Service;

import com.spring.multivendorfooddeliveryappv2.model.OrderStatus;
import com.spring.multivendorfooddeliveryappv2.model.Orders;

import java.util.List;

public interface OrdersService {
    Orders createOrder(String rest, String dish, Long customer);

    Orders changeOrderStatus(Long orderId, OrderStatus status);

    List<Orders> getAllOutForDeliveryOrdersLimit(int limit);
    List<Orders> getAllOutForDeliveryOrders();


    Orders saveOrder(Orders order);
}
