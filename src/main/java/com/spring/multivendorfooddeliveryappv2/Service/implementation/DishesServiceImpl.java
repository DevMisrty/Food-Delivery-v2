package com.spring.multivendorfooddeliveryappv2.Service.implementation;

import com.spring.multivendorfooddeliveryappv2.Service.DishesService;
import com.spring.multivendorfooddeliveryappv2.model.Cuisine;
import com.spring.multivendorfooddeliveryappv2.model.Dishes;
import com.spring.multivendorfooddeliveryappv2.model.Restaurant;
import com.spring.multivendorfooddeliveryappv2.respository.DishesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DishesServiceImpl implements DishesService {
    private final DishesRepository dishesRepository;

    @Override
    public List<Dishes> getAllDishesBasedOnCuisine(Cuisine cuisine) {
        List<Dishes> dishes = dishesRepository.findByCuisine(cuisine);
        dishes = dishes.stream()
                .filter(Dishes::isAvailable)
                .collect(Collectors.toList());
        return dishes;
    }

    @Override
    public Dishes getDishByNameAndRestaurant(String rest, String dish) {
        return dishesRepository.findByNameAndRestaurant_RestaurantName(dish,rest);
    }
}
