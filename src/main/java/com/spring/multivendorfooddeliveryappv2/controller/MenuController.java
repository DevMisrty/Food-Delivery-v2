package com.spring.multivendorfooddeliveryappv2.controller;

import com.spring.multivendorfooddeliveryappv2.Service.DishesService;
import com.spring.multivendorfooddeliveryappv2.Service.RestaurantService;
import com.spring.multivendorfooddeliveryappv2.model.Cuisine;
import com.spring.multivendorfooddeliveryappv2.model.Dishes;
import com.spring.multivendorfooddeliveryappv2.model.Restaurant;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/menu")
@RequiredArgsConstructor
public class MenuController {

    private final RestaurantService restaurantService;
    private final DishesService dishesService;

    @GetMapping("/rest/{rest}")
    public List<Dishes> getAllDishesFromRestaurant(@PathVariable String rest){
        return restaurantService.getMenuForRestaurant(rest).getDishesList();
    }

    @GetMapping("/cuisine/{cuisine}")
    public List<Dishes> getAllDishesBasedOnCuisine(@PathVariable String cuisine){
        Cuisine selectedCuisine = Cuisine.valueOf(cuisine.toUpperCase());
        return dishesService.getAllDishesBasedOnCuisine(selectedCuisine);
    }
}
