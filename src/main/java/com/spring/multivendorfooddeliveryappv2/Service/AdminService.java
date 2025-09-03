package com.spring.multivendorfooddeliveryappv2.Service;

import com.spring.multivendorfooddeliveryappv2.model.RestStatus;
import com.spring.multivendorfooddeliveryappv2.model.Restaurant;

import java.util.List;

public interface AdminService {

    Restaurant approvedRestaurant(String rest);

    List<Restaurant> getAllRestaurant();

    List<Restaurant> getAllRestaurant(RestStatus status);
}
