package com.spring.multivendorfooddeliveryappv2.controller;

import com.spring.multivendorfooddeliveryappv2.Service.AdminService;
import com.spring.multivendorfooddeliveryappv2.Service.RestaurantService;
import com.spring.multivendorfooddeliveryappv2.model.RestStatus;
import com.spring.multivendorfooddeliveryappv2.model.Restaurant;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController()
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/allRest")
    public List<Restaurant> getAllRestaurant(){
        return adminService.getAllRestaurant();
    }

    @GetMapping("/allRest/{status}")
    public List<Restaurant> getAllRestaurantByStatus(@PathVariable String status){
        RestStatus restStatus = RestStatus.valueOf(status.toUpperCase());
        return adminService.getAllRestaurant(restStatus);
    }

    @GetMapping("/approve/{rest}")
    public Restaurant getRestaurantApprove(@PathVariable String rest){
        return adminService.approvedRestaurant(rest);
    }
}
