package com.spring.multivendorfooddeliveryappv2;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class MultivendorFoodDeliveryAppV2Application {

    public static void main(String[] args) {
        SpringApplication.run(MultivendorFoodDeliveryAppV2Application.class, args);
    }

    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }
}
