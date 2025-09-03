package com.spring.multivendorfooddeliveryappv2.Service;

import com.spring.multivendorfooddeliveryappv2.dto.RestaurantLoginRequestDto;
import com.spring.multivendorfooddeliveryappv2.model.Dishes;
import com.spring.multivendorfooddeliveryappv2.model.RestStatus;
import com.spring.multivendorfooddeliveryappv2.model.Restaurant;
import org.springframework.data.repository.ListCrudRepository;

import java.util.List;

public interface RestaurantService {
    Restaurant addNewRestaurant(RestaurantLoginRequestDto requestDto);

    Restaurant getRestaurantByRestName(String restName);

    Restaurant updateRestaurantDetails(RestaurantLoginRequestDto requestDto, String rest);

    Restaurant addMenuToRestaurant(List<Dishes> dishes, String rest);

    Restaurant addNewDishInMenu(Dishes dish, String rest);

    Restaurant deleteDishFromMenu(String rest, String dish);

    Restaurant changeAvailability(String rest, String dish, Boolean availability);

    Restaurant getMenuForRestaurant(String rest);
}

