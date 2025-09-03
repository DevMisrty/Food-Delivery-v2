package com.spring.multivendorfooddeliveryappv2.controller;

import com.spring.multivendorfooddeliveryappv2.Service.RestaurantService;
import com.spring.multivendorfooddeliveryappv2.model.Dishes;
import com.spring.multivendorfooddeliveryappv2.model.Restaurant;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest")
@AllArgsConstructor
public class DishesController {

    private final RestaurantService restaurantService;

    @PostMapping("/addMenu/{rest}")
    public Restaurant addMenuToSpecifiedRestaurant(
            @RequestBody List<Dishes> dishes,
            @PathVariable String rest
            ){
        return restaurantService.addMenuToRestaurant(dishes,rest);
    }

    @PostMapping("/addDish/{rest}")
    public Restaurant addDishToRestaurant(
            @PathVariable String rest,
            @RequestBody Dishes dish
            ){
        return restaurantService.addNewDishInMenu(dish,rest);
    }

    @DeleteMapping("/delete/{rest}/{dish}")
    public Restaurant deleteDishFromRestaurant(
            @PathVariable String rest,
            @PathVariable String dish
    ){
        return restaurantService.deleteDishFromMenu(rest,dish);
    }
}
