package com.spring.multivendorfooddeliveryappv2.respository;

import com.spring.multivendorfooddeliveryappv2.model.RestStatus;
import com.spring.multivendorfooddeliveryappv2.model.Restaurant;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RestaurantRepository extends ListCrudRepository<Restaurant,Long> {
    Restaurant findByRestaurantName(String restaurantName);

    List<Restaurant> findByStatus(RestStatus status);

}
