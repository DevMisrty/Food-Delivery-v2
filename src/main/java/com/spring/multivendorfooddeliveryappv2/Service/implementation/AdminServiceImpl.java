package com.spring.multivendorfooddeliveryappv2.Service.implementation;

import com.spring.multivendorfooddeliveryappv2.Service.AdminService;
import com.spring.multivendorfooddeliveryappv2.model.RestStatus;
import com.spring.multivendorfooddeliveryappv2.model.Restaurant;
import com.spring.multivendorfooddeliveryappv2.respository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {


    private final RestaurantRepository restaurantRepository;

    @Override
    public List<Restaurant> getAllRestaurant() {
        return restaurantRepository.findAll();
    }

    @Override
    public List<Restaurant> getAllRestaurant(RestStatus status) {
        List<Restaurant> rest = restaurantRepository.findByStatus(status);
        return rest;
    }

    @Override
    public Restaurant approvedRestaurant(String rest) {
        Restaurant restaurant = restaurantRepository.findByRestaurantName(rest);
        restaurant.setStatus(RestStatus.APPROVED);
        return restaurantRepository.save(restaurant);
    }
}
