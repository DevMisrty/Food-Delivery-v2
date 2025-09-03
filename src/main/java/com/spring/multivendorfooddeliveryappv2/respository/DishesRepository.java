package com.spring.multivendorfooddeliveryappv2.respository;

import com.spring.multivendorfooddeliveryappv2.model.Cuisine;
import com.spring.multivendorfooddeliveryappv2.model.Dishes;
import com.spring.multivendorfooddeliveryappv2.model.Restaurant;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DishesRepository extends ListCrudRepository<Dishes,Long> {

    Dishes findByNameAndRestaurant_RestaurantName(String name, String restaurantRestaurantName);

    List<Dishes> findByCuisine(Cuisine cuisine);
}
