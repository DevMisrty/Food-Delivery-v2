package com.spring.multivendorfooddeliveryappv2.Service.implementation;

import com.spring.multivendorfooddeliveryappv2.Service.CustomerService;
import com.spring.multivendorfooddeliveryappv2.Service.DishesService;
import com.spring.multivendorfooddeliveryappv2.Service.OrdersService;
import com.spring.multivendorfooddeliveryappv2.model.*;
import com.spring.multivendorfooddeliveryappv2.respository.OrdersRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Limit;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrdersServiceImpl implements OrdersService {

    private final CustomerService customerService;
    private final DishesService dishesService;
    private final OrdersRepository ordersRepository;

    @Override
    @Transactional
    public Orders createOrder(String rest, String dish, Long customerId) {

        log.info("create Order method started");

        Customer customer = customerService.getCustomerById(customerId);
        Dishes dishes = dishesService.getDishByNameAndRestaurant(rest,dish);
        Orders orders = Orders.builder()
                .dishName(dishes.getName())
                .customers(customer)
                .mode(PaymentMode.COD)
                .restaurantName(dishes.getRestaurant().getRestaurantName())
                .status(OrderStatus.PLACED)
                .orderedAt(LocalDateTime.now())
                .price(dishes.getPrice())
                .build();

        log.info("create Order method ended");
        return ordersRepository.save(orders);
    }

    @Override
    public Orders changeOrderStatus(Long orderId, OrderStatus status) {
        Orders order = ordersRepository.findById(orderId).orElseThrow();
        if(order.getStatus()!= OrderStatus.DELIVERED){
            order.setStatus(status);
        }
        return ordersRepository.save(order);
    }

    @Override
    public List<Orders> getAllOutForDeliveryOrdersLimit(int limit) {
        return ordersRepository.findByStatus(OrderStatus.OUT_FOR_DELIVERY, Limit.of(limit))
                .stream()
                .filter(order -> order.getAgent()==null)
                .collect(Collectors.toList());
    }

    @Override
    public List<Orders> getAllOutForDeliveryOrders() {
        return ordersRepository.findByStatus(OrderStatus.OUT_FOR_DELIVERY)
                .stream()
                .filter(order -> order.getAgent()!=null)
                .collect(Collectors.toList());
    }

    @Override
    public Orders saveOrder(Orders order) {
        return ordersRepository.save(order);
    }
}
