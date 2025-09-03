package com.spring.multivendorfooddeliveryappv2.Service.implementation;

import com.spring.multivendorfooddeliveryappv2.Service.RestaurantService;
import com.spring.multivendorfooddeliveryappv2.dto.RestaurantLoginRequestDto;
import com.spring.multivendorfooddeliveryappv2.model.Dishes;
import com.spring.multivendorfooddeliveryappv2.model.RestStatus;
import com.spring.multivendorfooddeliveryappv2.model.Restaurant;
import com.spring.multivendorfooddeliveryappv2.model.Users;
import com.spring.multivendorfooddeliveryappv2.respository.DishesRepository;
import com.spring.multivendorfooddeliveryappv2.respository.RestaurantRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RestaurantServiceImpl implements RestaurantService {

    private final ModelMapper modelMapper;
    private final RestaurantRepository restaurantRepository;
    private final DishesRepository dishesRepository;

    @Override
    public Restaurant addNewRestaurant(RestaurantLoginRequestDto requestDto) {
        Restaurant restaurant = modelMapper.map(requestDto, Restaurant.class);
        Users users = modelMapper.map(requestDto, Users.class);
        restaurant.setUsers(users);
        return restaurantRepository.save(restaurant);
    }

    @Override
    public Restaurant getRestaurantByRestName(String restName) {
        return restaurantRepository.findByRestaurantName(restName);
    }

    @Override
    public Restaurant updateRestaurantDetails(RestaurantLoginRequestDto requestDto, String rest) {
        Restaurant restaurant = restaurantRepository.findByRestaurantName(rest);
        Users users = modelMapper.map(requestDto,Users.class);
        users.setId(restaurant.getUsers().getId());

        restaurant.setRestaurantName(requestDto.getRestaurantName());
        restaurant.setUsers(users);
        return restaurantRepository.save(restaurant);
    }

    @Override
    @Transactional
    public Restaurant addMenuToRestaurant(List<Dishes> dishes, String rest) {
        Restaurant restaurant = restaurantRepository.findByRestaurantName(rest);
        restaurant.getDishesList().addAll(dishes);

        for(Dishes dish : dishes){
            dish.setRestaurant(restaurant);
        }

        return restaurantRepository.save(restaurant);
    }

    @Override
    public Restaurant addNewDishInMenu(Dishes dish, String rest) {
        Restaurant restaurant = restaurantRepository.findByRestaurantName(rest);
        restaurant.getDishesList().add(dish);
        dish.setRestaurant(restaurant);
        return restaurantRepository.save(restaurant);
    }

    @Override
    public Restaurant deleteDishFromMenu(String rest, String dish) {
        Restaurant restaurant = restaurantRepository.findByRestaurantName(rest);
        List<Dishes> menu = restaurant.getDishesList().stream()
                .filter(dishes -> !dishes.getName().equals(dish))
                .collect(Collectors.toList());
        restaurant.setDishesList(menu);
        return restaurantRepository.save(restaurant);
    }

    @Override
    public Restaurant changeAvailability(String rest, String dish, Boolean availability) {
        Dishes dishes = dishesRepository.findByNameAndRestaurant_RestaurantName(dish, rest);
        dishes.setAvailable(availability);
        dishesRepository.save(dishes);
        return restaurantRepository.findByRestaurantName(rest);
    }

    @Override
    public Restaurant getMenuForRestaurant(String rest) {
        Restaurant restaurant = restaurantRepository.findByRestaurantName(rest);
        List<Dishes> dishes = restaurant.getDishesList()
                .stream()
                .filter(Dishes::isAvailable)
                .collect(Collectors.toList());
        restaurant.setDishesList(dishes);
        return restaurant;
    }
}
