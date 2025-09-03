package com.spring.multivendorfooddeliveryappv2.dto;

import com.spring.multivendorfooddeliveryappv2.model.ROLE;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor @AllArgsConstructor
@Builder
public class RestaurantLoginRequestDto {

    private String firstName;
    private String lastName;
    private  String email;
    private String password;
    private ROLE role = ROLE.RESTAURANT_OWNER;
    private String restaurantName;
}
