package com.spring.multivendorfooddeliveryappv2.controller;

import com.spring.multivendorfooddeliveryappv2.Service.OrdersService;
import com.spring.multivendorfooddeliveryappv2.Service.RestaurantService;
import com.spring.multivendorfooddeliveryappv2.dto.RestaurantLoginRequestDto;
import com.spring.multivendorfooddeliveryappv2.model.OrderStatus;
import com.spring.multivendorfooddeliveryappv2.model.Orders;
import com.spring.multivendorfooddeliveryappv2.model.Restaurant;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rest")
@RequiredArgsConstructor
public class RestaurantController {

    private final RestaurantService restaurantService;
    private final OrdersService ordersService;

    @PostMapping("/add")
    public Restaurant addNewRestaurant(@RequestBody RestaurantLoginRequestDto requestDto){
        return restaurantService.addNewRestaurant(requestDto);
    }

    @GetMapping("/{rest}")
    public Restaurant getRestaurantDetails(@PathVariable String rest){
        return restaurantService.getRestaurantByRestName(rest);
    }

    @PostMapping("/update/{rest}")
    public Restaurant updateRestaurantDetails(
            @RequestBody RestaurantLoginRequestDto requestDto,
            @PathVariable String rest){
        return restaurantService.updateRestaurantDetails(requestDto,rest);
    }

    @GetMapping("/setAvailability/{rest}/{dish}/{availability}")
    public Restaurant setAvailabilityOfDish(
            @PathVariable String rest,
            @PathVariable String dish,
            @PathVariable Boolean availability
    ){
        return restaurantService.changeAvailability(rest,dish,availability);
    }

    @GetMapping("/orderStatus/{orderId}/{status}")
    public Orders changeOrderStatus(@PathVariable Long orderId,@PathVariable String status){
        OrderStatus orderStatus = OrderStatus.valueOf(status.toUpperCase());
        return ordersService.changeOrderStatus(orderId,orderStatus);
    }
}
