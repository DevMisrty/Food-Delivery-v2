package com.spring.multivendorfooddeliveryappv2.controller;

import com.spring.multivendorfooddeliveryappv2.Service.OrdersService;
import com.spring.multivendorfooddeliveryappv2.model.Orders;
import lombok.*;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrdersController {

    private final OrdersService ordersService;

    @GetMapping("/placed/{rest}/{dish}/{customerId}")
    public Orders placeTheOrders(@PathVariable String rest, @PathVariable Long customerId, @PathVariable String dish){
        return ordersService.createOrder(rest,dish,customerId);
    }
}
