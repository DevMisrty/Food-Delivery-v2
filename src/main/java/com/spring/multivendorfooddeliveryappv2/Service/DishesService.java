package com.spring.multivendorfooddeliveryappv2.Service;

import com.spring.multivendorfooddeliveryappv2.model.Cuisine;
import com.spring.multivendorfooddeliveryappv2.model.Dishes;
import com.spring.multivendorfooddeliveryappv2.model.Restaurant;

import java.util.List;

public interface DishesService {

    List<Dishes> getAllDishesBasedOnCuisine(Cuisine cuisine);

    Dishes getDishByNameAndRestaurant(String rest, String dish);
}
